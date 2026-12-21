module net.dontcode.core{
    requires org.slf4j;
    requires com.fasterxml.jackson.annotation;
    requires jakarta.json;
    requires jakarta.json.bind;
    exports net.dontcode.core;
    exports net.dontcode.core.project;
    exports net.dontcode.core.repository;
    exports net.dontcode.core.store;
}
