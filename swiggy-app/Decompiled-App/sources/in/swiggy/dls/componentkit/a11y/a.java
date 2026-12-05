package in.swiggy.dls.componentkit.a11y;

import android.view.View;
import androidx.core.view.accessibility.e;
import androidx.core.view.b;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f79915a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f79916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Boolean f79917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Boolean f79918e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f79919f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f79920g;

    public a(String str, String str2, String str3, Boolean bool, Boolean bool2, View view, String str4) {
        this.f79915a = str;
        this.b = str2;
        this.f79916c = str3;
        this.f79917d = bool;
        this.f79918e = bool2;
        this.f79919f = view;
        this.f79920g = str4;
    }

    @Override // androidx.core.view.b
    public final void onInitializeAccessibilityNodeInfo(View view, e eVar) {
        view.getClass();
        super.onInitializeAccessibilityNodeInfo(view, eVar);
        String str = this.f79915a;
        if (str != null) {
            eVar.n(str);
        }
        String str2 = this.b;
        if (str2 != null) {
            eVar.b(new androidx.core.view.accessibility.b(16, str2));
        }
        String str3 = this.f79916c;
        if (str3 != null) {
            eVar.w(str3);
        }
        Boolean bool = this.f79917d;
        if (bool != null) {
            eVar.z(bool.booleanValue());
        }
        Boolean bool2 = this.f79918e;
        if (bool2 != null) {
            eVar.s(bool2.booleanValue());
        }
        View view2 = this.f79919f;
        if (view2 != null) {
            eVar.E(view2);
        }
        String str4 = this.f79920g;
        if (str4 != null) {
            eVar.r(str4);
        }
    }
}
