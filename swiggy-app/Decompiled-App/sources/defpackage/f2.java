package defpackage;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f27443a;

    static {
        Deobfuscator$devicefingerprint$Release.getString(-34769610855811L);
        Deobfuscator$devicefingerprint$Release.getString(-34881280005507L);
    }

    public f2(Context context) {
        Deobfuscator$devicefingerprint$Release.getString(-33944977134979L);
        context.getClass();
        this.f27443a = context;
    }

    public static boolean b(Context context, String str) {
        try {
            Object systemService = context.getSystemService(Deobfuscator$devicefingerprint$Release.getString(-33979336873347L));
            if (systemService == null) {
                throw new NullPointerException(Deobfuscator$devicefingerprint$Release.getString(-34039466415491L));
            }
            List<AccessibilityServiceInfo> enabledAccessibilityServiceList = ((AccessibilityManager) systemService).getEnabledAccessibilityServiceList(-1);
            Deobfuscator$devicefingerprint$Release.getString(-34404538635651L);
            enabledAccessibilityServiceList.getClass();
            if (!(enabledAccessibilityServiceList instanceof Collection) || !enabledAccessibilityServiceList.isEmpty()) {
                Iterator<T> it = enabledAccessibilityServiceList.iterator();
                while (it.hasNext()) {
                    String id = ((AccessibilityServiceInfo) it.next()).getId();
                    Deobfuscator$devicefingerprint$Release.getString(-34443193341315L);
                    id.getClass();
                    if (StringsKt.K(id, str, false)) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return false;
        }
    }

    public final boolean a() {
        String string = Deobfuscator$devicefingerprint$Release.getString(-34468963145091L);
        Context context = this.f27443a;
        return b(context, string) || b(context, Deobfuscator$devicefingerprint$Release.getString(-34580632294787L));
    }
}
