package androidx.navigation;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import androidx.core.view.d2;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@r0("activity")
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/navigation/b;", "Landroidx/navigation/s0;", "Landroidx/navigation/a;", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class b extends s0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f10947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Activity f10948d;

    public b(Context context) {
        this.f10947c = context;
        for (Object obj : kotlin.sequences.q.c(new androidx.compose.foundation.text.v0(15), context)) {
            if (((Context) obj) instanceof Activity) {
                this.f10948d = (Activity) obj;
            }
        }
        obj = null;
        this.f10948d = (Activity) obj;
    }

    @Override // androidx.navigation.s0
    public final a0 a() {
        return new a(this);
    }

    @Override // androidx.navigation.s0
    public final a0 c(a0 a0Var, Bundle bundle, h0 h0Var) {
        Intent intent;
        int intExtra;
        a aVar = (a) a0Var;
        Intent intentJ = aVar.j();
        androidx.navigation.internal.j jVar = aVar.b;
        if (intentJ == null) {
            androidx.work.impl.model.p.g(androidx.camera.camera2.internal.l.r(new StringBuilder("Destination "), jVar.f11041e, " does not have an Intent set."));
            return null;
        }
        Intent intent2 = new Intent(aVar.j());
        if (bundle != null) {
            intent2.putExtras(bundle);
            String strI = aVar.i();
            if (strI != null && strI.length() != 0) {
                StringBuffer stringBuffer = new StringBuffer();
                Matcher matcher = Pattern.compile("\\{(.+?)\\}").matcher(strI);
                while (matcher.find()) {
                    String strGroup = matcher.group(1);
                    strGroup.getClass();
                    if (!bundle.containsKey(strGroup)) {
                        d2.p("Could not find ", strGroup, " in ", bundle, " to fill data pattern ", strI);
                        return null;
                    }
                    matcher.appendReplacement(stringBuffer, "");
                    j jVar2 = (j) aVar.d().get(strGroup);
                    o0 o0VarA = jVar2 != null ? jVar2.a() : null;
                    stringBuffer.append(o0VarA != null ? o0VarA.f(o0VarA.a(bundle, strGroup)) : Uri.encode(String.valueOf(bundle.get(strGroup))));
                }
                matcher.appendTail(stringBuffer);
                intent2.setData(Uri.parse(stringBuffer.toString()));
            }
        }
        Activity activity = this.f10948d;
        if (activity == null) {
            intent2.addFlags(268435456);
        }
        if (h0Var != null && h0Var.f10984a) {
            intent2.addFlags(536870912);
        }
        if (activity != null && (intent = activity.getIntent()) != null && (intExtra = intent.getIntExtra("android-support-navigation:ActivityNavigator:current", 0)) != 0) {
            intent2.putExtra("android-support-navigation:ActivityNavigator:source", intExtra);
        }
        intent2.putExtra("android-support-navigation:ActivityNavigator:current", jVar.f11041e);
        Context context = this.f10947c;
        Resources resources = context.getResources();
        if (h0Var != null) {
            int i2 = h0Var.f10990h;
            int i3 = h0Var.f10991i;
            if ((i2 <= 0 || !Intrinsics.e(resources.getResourceTypeName(i2), "animator")) && (i3 <= 0 || !Intrinsics.e(resources.getResourceTypeName(i3), "animator"))) {
                intent2.putExtra("android-support-navigation:ActivityNavigator:popEnterAnim", i2);
                intent2.putExtra("android-support-navigation:ActivityNavigator:popExitAnim", i3).getClass();
            } else {
                Log.w("ActivityNavigator", "Activity destinations do not support Animator resource. Ignoring popEnter resource " + resources.getResourceName(i2) + " and popExit resource " + resources.getResourceName(i3) + " when launching " + aVar);
            }
        }
        context.startActivity(intent2);
        if (h0Var != null && activity != null) {
            int i4 = h0Var.f10988f;
            int i5 = h0Var.f10989g;
            if ((i4 > 0 && Intrinsics.e(resources.getResourceTypeName(i4), "animator")) || (i5 > 0 && Intrinsics.e(resources.getResourceTypeName(i5), "animator"))) {
                Log.w("ActivityNavigator", "Activity destinations do not support Animator resource. Ignoring enter resource " + resources.getResourceName(i4) + " and exit resource " + resources.getResourceName(i5) + "when launching " + aVar);
                return null;
            }
            if (i4 >= 0 || i5 >= 0) {
                if (i4 < 0) {
                    i4 = 0;
                }
                activity.overridePendingTransition(i4, i5 >= 0 ? i5 : 0);
            }
        }
        return null;
    }

    @Override // androidx.navigation.s0
    public final boolean j() {
        Activity activity = this.f10948d;
        if (activity == null) {
            return false;
        }
        activity.finish();
        return true;
    }
}
