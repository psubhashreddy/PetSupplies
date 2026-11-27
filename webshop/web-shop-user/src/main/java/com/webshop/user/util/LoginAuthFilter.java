/**
 * 
 */
package com.webshop.user.util;

import java.io.IOException;
import java.util.logging.Logger;

import javax.inject.Inject;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.webshop.core.entity.User;
import com.webshop.core.utils.Constants;

/**
 * This class is for filtering the unauthorised access to the view pages
 * 
 * @author speddyre
 * @date 3rd June 2015
 */
public class LoginAuthFilter implements Filter
{

   @Inject
   private transient Logger logger;

   /*
    * (non-Javadoc)
    * @see javax.servlet.Filter#destroy()
    */
   @Override
   public void destroy()
   {

   }

   /**
    * This method is for checking user aunthentication to access the xhtml files without login (non-Javadoc)
    * 
    * @see javax.servlet.Filter#doFilter(javax.servlet.ServletRequest, javax.servlet.ServletResponse, javax.servlet.FilterChain)
    * @param request , response filterChain
    * @throws IOException , ServletException
    */
   public final void doFilter(final ServletRequest request, final ServletResponse response, final FilterChain filterChain) throws IOException, ServletException
   {
      HttpServletRequest httpRequest = (HttpServletRequest) request;
      HttpServletResponse httpResponse = (HttpServletResponse) response;

      httpResponse.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
      httpResponse.setHeader("Pragma", "no-cache");
      httpResponse.setDateHeader("Expires", 0);
      httpResponse.setHeader("X-Content-Type-Options", "nosniff");
      httpResponse.setHeader("X-Frame-Options", "DENY");
      httpResponse.setHeader("Referrer-Policy", "strict-origin-when-cross-origin");
      httpResponse.setHeader("Content-Security-Policy", "default-src 'self'; script-src 'self'; style-src 'self'; img-src 'self' data:");

      logger.info(" *** In LoginAuthFilter ***");
      User user = null;
      HttpSession session = httpRequest.getSession(false);
      if (session != null)
      {
         user = (User) session.getAttribute(Constants.LOGGED_IN_USER);
      }

      if (user == null)
      {
         logger.info(" *** No User logged in ***");
         String contextPath = httpRequest.getContextPath();
         httpResponse.sendRedirect(contextPath + "/login.xhtml");
      }
      else
      {
         logger.info(" *** User logged in ***");
         filterChain.doFilter(request, response);
      }

   }

   /*
    * (non-Javadoc)
    * @see javax.servlet.Filter#init(javax.servlet.FilterConfig)
    */
   @Override
   public void init(FilterConfig arg0) throws ServletException
   {

   }

}
