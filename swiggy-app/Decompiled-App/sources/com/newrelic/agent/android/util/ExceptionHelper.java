package com.newrelic.agent.android.util;

import com.newrelic.agent.android.harvest.AgentHealth;
import com.newrelic.agent.android.harvest.AgentHealthException;
import com.newrelic.agent.android.harvest.type.HarvestErrorCodes;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import defpackage.w;
import java.io.EOFException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.ConnectException;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLException;

/* JADX INFO: loaded from: classes.dex */
public class ExceptionHelper implements HarvestErrorCodes {
    private static final AgentLog log = AgentLogManager.getAgentLog();

    public static int exceptionToErrorCode(Exception exc) {
        com.airbnb.lottie.compose.a.y("ExceptionHelper: exception ", exc.getClass().getName(), " to error code.", log);
        if (exc instanceof UnknownHostException) {
            return HarvestErrorCodes.NSURLErrorDNSLookupFailed;
        }
        if (exc instanceof SocketTimeoutException) {
            return HarvestErrorCodes.NSURLErrorTimedOut;
        }
        if (exc instanceof ConnectException) {
            return HarvestErrorCodes.NSURLErrorCannotConnectToHost;
        }
        if (exc instanceof MalformedURLException) {
            return HarvestErrorCodes.NSURLErrorBadURL;
        }
        if (exc instanceof SSLException) {
            return HarvestErrorCodes.NSURLErrorSecureConnectionFailed;
        }
        if (exc instanceof FileNotFoundException) {
            return HarvestErrorCodes.NRURLErrorFileDoesNotExist;
        }
        if (exc instanceof EOFException) {
            return HarvestErrorCodes.NSURLErrorRequestBodyStreamExhausted;
        }
        if (exc instanceof IOException) {
            recordSupportabilityMetric(exc, "IOException");
            return -1;
        }
        if (exc instanceof RuntimeException) {
            recordSupportabilityMetric(exc, "RuntimeException");
        }
        return -1;
    }

    public static void recordSupportabilityMetric(Exception exc, String str) {
        AgentHealthException agentHealthException = new AgentHealthException(exc);
        if ((agentHealthException.getStackTrace() != null) && (agentHealthException.getStackTrace().length > 0)) {
            StackTraceElement stackTraceElement = agentHealthException.getStackTrace()[0];
            AgentLog agentLog = log;
            String sourceClass = agentHealthException.getSourceClass();
            String sourceMethod = agentHealthException.getSourceMethod();
            String fileName = stackTraceElement.getFileName();
            int lineNumber = stackTraceElement.getLineNumber();
            String exceptionClass = agentHealthException.getExceptionClass();
            String message = agentHealthException.getMessage();
            StringBuilder sbW = w.w("ExceptionHelper: ", sourceClass, ":", sourceMethod, "(");
            androidx.compose.ui.unit.a.y(sbW, fileName, ":", lineNumber, ") ");
            androidx.compose.ui.unit.a.z(sbW, str, "[", exceptionClass, "] ");
            sbW.append(message);
            agentLog.error(sbW.toString());
            AgentHealth.noticeException(agentHealthException, str);
        }
    }
}
