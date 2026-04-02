CREATE OR REPLACE FUNCTION GET_MONGO_REVIEWS RETURN CLOB IS
  req   UTL_HTTP.REQ;
  resp  UTL_HTTP.RESP;
  val   VARCHAR2(32767);
  res   CLOB;
BEGIN
  DBMS_LOB.createtemporary(res, FALSE);

  req := UTL_HTTP.BEGIN_REQUEST('http://localhost:8080/steam_reviews?pagesize=1009', 'GET', 'HTTP/1.1');

  UTL_HTTP.SET_AUTHENTICATION(req, 'admin', 'secret');
  resp := UTL_HTTP.GET_RESPONSE(req);

  BEGIN
    LOOP
      UTL_HTTP.READ_TEXT(resp, val);
      DBMS_LOB.writeappend(res, LENGTH(val), val);
    END LOOP;
  EXCEPTION
    WHEN UTL_HTTP.END_OF_BODY THEN
      UTL_HTTP.END_RESPONSE(resp);
  END;

  RETURN res;
END;
/