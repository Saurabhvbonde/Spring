package aop;

import java.util.List;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class MethodServiceExecution {
	@Before("execution(public void addAccount())")
	public void beforeAddAccountAdvice() {
		System.out.println("Executing @Before addAccount()");
	}
	@AfterReturning(pointcut="execution(*aop.AccountDAO.findAccounts(..))",returning="result")
	public void afterReturningFindAccountAdvice(JoinPoint theJoinPoint,List<Account>result) {
		String method=theJoinPoint.getSignature().toString();
		System.out.println("Executing AfterReturning :"+method);
		System.out.println("Result :"+result);
	}
	@AfterThrowing(pointcut="execution(*aop.AccountDAO.findAccounts(..))",throwing="theExc")
	public void afterThrowingFindAccountAdvice(JoinPoint theJoinPoint,Throwable theExc) {
		String method=theJoinPoint.getSignature().toShortString();
		System.out.println("Executing AfterThrowing :"+method);
		System.out.println("Exception :"+theExc.getMessage());
	}
	
	@Pointcut("execution(*aop.accountDao.transfer_amount(..))")
	private void select_amount() {}
	@Around("select_amount()")
	public Object around_advice(ProceedingJoinPoint tp) throws Throwable{
		String method = tp.getSignature().toShortString();
		System.out.println("Executing @around method:"+method);
		long begin = System.currentTimeMillis();
		System.out.println("Begin ==="+begin);
		Object result = tp.proceed();
		long end = System.currentTimeMillis();
		System.out.println("End ==="+end);
		
		long duration = end - begin ;
		
		System.out.println("Duration:===>"+duration/1000.0);
		System.out.println("Result:===>"+result);
		return result;
		
	}

}
