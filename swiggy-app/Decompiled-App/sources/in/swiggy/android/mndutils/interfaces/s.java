package in.swiggy.android.mndutils.interfaces;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public interface s {
    static void a(s sVar, String str, boolean z, String str2) {
        in.swiggy.android.discovery.services.o oVar = (in.swiggy.android.discovery.services.o) sVar;
        oVar.getClass();
        str2.getClass();
        in.swiggy.android.commonapp.navigator.c cVarE = oVar.E();
        if (cVarE != null) {
            Fragment fragment = oVar.f42409a;
            fragment.getClass();
            dagger.a aVar = cVarE.f31352d;
            if (aVar == null) {
                Intrinsics.l("menuLaunchService");
                throw null;
            }
            Object obj = aVar.get();
            obj.getClass();
            FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
            fragmentActivityRequireActivity.getClass();
            in.swiggy.android.menupage.d.e((in.swiggy.android.menupage.d) obj, fragmentActivityRequireActivity, str, Boolean.valueOf(z), str2, null, null, null, null, 0L, null, null, 3072);
        }
    }
}
