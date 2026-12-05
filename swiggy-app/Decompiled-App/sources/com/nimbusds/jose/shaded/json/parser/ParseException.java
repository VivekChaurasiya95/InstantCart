package com.nimbusds.jose.shaded.json.parser;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
public class ParseException extends Exception {
    private static final long serialVersionUID = 8879024178584091857L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f25043a;

    public ParseException(int i2, int i3, Object obj) {
        super(a(i2, i3, obj));
        this.f25043a = obj;
    }

    public static String a(int i2, int i3, Object obj) {
        StringBuilder sb = new StringBuilder();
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
        } else if (i3 == 2) {
            sb.append("Unexpected exception ");
            sb.append(obj);
            sb.append(" occur at position ");
            sb.append(i2);
            sb.append(CLConstants.DOT_SALT_DELIMETER);
        } else if (i3 == 3) {
            sb.append("Unexpected End Of File position ");
            sb.append(i2);
            sb.append(ComposeSessionReplayConstants.Formats.COLON_SPACE);
            sb.append(obj);
        } else if (i3 == 4) {
            sb.append("Unexpected unicode escape sequence ");
            sb.append(obj);
            sb.append(" at position ");
            sb.append(i2);
            sb.append(CLConstants.DOT_SALT_DELIMETER);
        } else if (i3 == 5) {
            sb.append("Unexpected duplicate key:");
            sb.append(obj);
            sb.append(" at position ");
            sb.append(i2);
            sb.append(CLConstants.DOT_SALT_DELIMETER);
        } else if (i3 == 6) {
            sb.append("Unexpected leading 0 in digit for token:");
            sb.append(obj);
            sb.append(" at position ");
            sb.append(i2);
            sb.append(CLConstants.DOT_SALT_DELIMETER);
        } else {
            sb.append("Unkown error at position ");
            sb.append(i2);
            sb.append(CLConstants.DOT_SALT_DELIMETER);
        }
        return sb.toString();
    }
}
