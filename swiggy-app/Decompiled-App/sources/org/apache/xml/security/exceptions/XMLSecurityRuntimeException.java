package org.apache.xml.security.exceptions;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.text.MessageFormat;
import org.apache.xml.security.utils.I18n;

/* JADX INFO: loaded from: classes8.dex */
public class XMLSecurityRuntimeException extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Exception f89082a;
    protected String b;

    public XMLSecurityRuntimeException(String str, Object[] objArr, Exception exc) {
        super(MessageFormat.format(I18n.b(str), objArr));
        this.b = str;
        this.f89082a = exc;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        synchronized (System.err) {
            try {
                super.printStackTrace(System.err);
                Exception exc = this.f89082a;
                if (exc != null) {
                    exc.printStackTrace(System.err);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Throwable
    public String toString() {
        String name = getClass().getName();
        String localizedMessage = super.getLocalizedMessage();
        if (localizedMessage != null) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(name);
            stringBuffer.append(ComposeSessionReplayConstants.Formats.COLON_SPACE);
            stringBuffer.append(localizedMessage);
            name = stringBuffer.toString();
        }
        if (this.f89082a == null) {
            return name;
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(name);
        stringBuffer2.append("\nOriginal Exception was ");
        stringBuffer2.append(this.f89082a.toString());
        return stringBuffer2.toString();
    }

    public XMLSecurityRuntimeException(String str, Exception exc) {
        super(I18n.a(str, exc));
        this.b = str;
        this.f89082a = exc;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        super.printStackTrace(printStream);
        Exception exc = this.f89082a;
        if (exc != null) {
            exc.printStackTrace(printStream);
        }
    }

    public XMLSecurityRuntimeException() {
        super("Missing message string");
        this.b = null;
        this.f89082a = null;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        super.printStackTrace(printWriter);
        Exception exc = this.f89082a;
        if (exc != null) {
            exc.printStackTrace(printWriter);
        }
    }
}
