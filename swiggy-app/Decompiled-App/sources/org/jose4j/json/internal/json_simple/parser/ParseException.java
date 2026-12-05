package org.jose4j.json.internal.json_simple.parser;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public class ParseException extends Exception {
    private static final long serialVersionUID = -7880698968187728547L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f90166a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f90167c;

    public ParseException(int i2, int i3, Object obj) {
        this.f90167c = i2;
        this.f90166a = i3;
        this.b = obj;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        StringBuilder sb = new StringBuilder();
        Object obj = this.b;
        int i2 = this.f90167c;
        int i3 = this.f90166a;
        if (i3 == 0) {
            sb.append("Unexpected character (");
            sb.append(obj);
            sb.append(") at position ");
            sb.append(i2);
            sb.append(CLConstants.DOT_SALT_DELIMETER);
        } else if (i3 == 1) {
            sb.append("Unexpected token ");
            sb.append(obj);
            sb.append(" at position ");
            sb.append(i2);
            sb.append(CLConstants.DOT_SALT_DELIMETER);
        } else if (i3 != 2) {
            sb.append("Unknown error at position ");
            sb.append(i2);
            sb.append(CLConstants.DOT_SALT_DELIMETER);
        } else {
            sb.append("Unexpected exception at position ");
            sb.append(i2);
            sb.append(ComposeSessionReplayConstants.Formats.COLON_SPACE);
            sb.append(obj);
        }
        return sb.toString();
    }
}
