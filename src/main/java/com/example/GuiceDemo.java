package com.example;

import com.google.inject.persist.PersistFilter;
import com.google.inject.servlet.GuiceFilter;
import com.google.inject.servlet.ServletModule;
import com.google.inject.Guice;
import com.google.inject.Injector;
import com.google.inject.persist.jpa.JpaPersistModule;

import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.ee10.servlet.ServletContextHandler;

public class GuiceDemo {
    static class MyServletModule extends ServletModule {

        @Override
        protected void configureServlets() {
            install(new JpaPersistModule("myFirstJpaUnit"));
            filter("/*").through(PersistFilter.class);
            bind(EmployeeService.class).to(EmployeeServiceImpl.class);
            serve("/employee").with(EmployeeServlet.class);
        }
    }

    public static void main(String[] args) throws Exception {
        Injector eventListenerInjector = Guice.createInjector();

        Server server = new Server(8080);
        ServletContextHandler context = new ServletContextHandler("/");
        context.addEventListener(eventListenerInjector.getInstance(MyGuiceServletConfig.class));
        context.addFilter(GuiceFilter.class, "/*", null);
        server.setHandler(context);
        server.start();
    }
}