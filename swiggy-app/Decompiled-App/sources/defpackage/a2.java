package defpackage;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class a2 {
    public static final HashMap a(a2 a2Var) {
        a2Var.getClass();
        HashMap map = new HashMap();
        Scanner scanner = new Scanner(new File("/proc/cpuinfo"));
        while (scanner.hasNextLine()) {
            String strNextLine = scanner.nextLine();
            strNextLine.getClass();
            List listSplit$default = StringsKt__StringsKt.split$default(strNextLine, new String[]{ComposeSessionReplayConstants.Formats.COLON_SPACE}, false, 0, 6, null);
            if (listSplit$default.size() > 1) {
                String str = (String) listSplit$default.get(0);
                int length = str.length() - 1;
                int i2 = 0;
                boolean z = false;
                while (i2 <= length) {
                    boolean z2 = Intrinsics.f(str.charAt(!z ? i2 : length), 32) <= 0;
                    if (z) {
                        if (!z2) {
                            break;
                        }
                        length--;
                    } else if (z2) {
                        i2++;
                    } else {
                        z = true;
                    }
                }
                String string = str.subSequence(i2, length + 1).toString();
                String str2 = (String) listSplit$default.get(1);
                int length2 = str2.length() - 1;
                int i3 = 0;
                boolean z3 = false;
                while (i3 <= length2) {
                    boolean z4 = Intrinsics.f(str2.charAt(!z3 ? i3 : length2), 32) <= 0;
                    if (z3) {
                        if (!z4) {
                            break;
                        }
                        length2--;
                    } else if (z4) {
                        i3++;
                    } else {
                        z3 = true;
                    }
                }
                map.put(string, str2.subSequence(i3, length2 + 1).toString());
            }
        }
        return map;
    }
}
