package com.example.demo.config;

import org.springframework.stereotype.Component;
import java.util.List;
import com.example.demo.model.security.Privilege;
import com.example.demo.repository.PrivilegeRepository;
import com.example.demo.repository.RoleRepository;
import com.example.demo.repository.UsuarioRepository;
import com.example.demo.model.Usuario;
import com.example.demo.model.security.Role;
import jakarta.transaction.Transactional;
import java.util.Arrays;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Collection;

@Component
public class SetupDataLoader implements ApplicationListener<ContextRefreshedEvent> {//carga los permisos y roles al iniciar Spring

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PrivilegeRepository privilegeRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UsuarioRepository usuarioRepository;

   

    private boolean alreadySetup = false;

    @Override 
    public void onApplicationEvent(ContextRefreshedEvent event){

        if(alreadySetup)
            return;

          Privilege readPrivilege
          = createPrivilegeIfNotFound("READ_PRIVILEGE");//permiso de lectura
        Privilege writePrivilege
          = createPrivilegeIfNotFound("WRITE_PRIVILEGE");//permiso de esscritura
 
        List<Privilege> adminPrivileges = Arrays.asList(//agrupa los permisos del administrador, lectura y escritura
          readPrivilege, writePrivilege);

        createRoleIfNotFound("ROLE_ADMIN", adminPrivileges);//crea el rol admin
        createRoleIfNotFound("ROLE_USER", Arrays.asList(readPrivilege));//crea el rol user, solo lectura

        Role adminRole = roleRepository.findByName("ROLE_ADMIN");//crea un user con rol admin
        Usuario user = new Usuario();
        user.setNombre("Test");  
        user.setPassword(passwordEncoder.encode("test"));
        user.setEmail("test@test.com");
        user.setRoles(Arrays.asList(adminRole));
        
        usuarioRepository.save(user);

        alreadySetup = true;

    }

    @Transactional 
    Privilege createPrivilegeIfNotFound(String name){//método 

         Privilege privilege = privilegeRepository.findByName(name);

        if (privilege == null) {
        privilege = new Privilege();
        privilege.setName(name);
        privilegeRepository.save(privilege);
      }
          return privilege;  

    }

    @Transactional 
    Role createRoleIfNotFound(String name, Collection<Privilege> privileges){

        Role role = roleRepository.findByName(name);

        if(role == null){
            role = new Role();
            role.setName(name);
            role.setPrivileges(privileges);//se establece la relación con privilege
            roleRepository.save(role);
        }

        return role;
    }

}