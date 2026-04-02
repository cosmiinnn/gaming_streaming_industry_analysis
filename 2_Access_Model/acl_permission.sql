BEGIN
  DBMS_NETWORK_ACL_ADMIN.APPEND_HOST_ACE(
    host       => 'localhost',
    lower_port => 8080,
    upper_port => 8080,
    ace        => xs$ace_type(privilege_list => xs$name_list('http'),
                              principal_name => 'PROIECT_INTEGRARE',
                              principal_type => xs_acl.ptype_db)
  );
END;
/