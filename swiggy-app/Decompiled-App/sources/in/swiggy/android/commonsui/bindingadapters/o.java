package in.swiggy.android.commonsui.bindingadapters;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class o extends androidx.core.view.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f32197a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f32198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Boolean f32199d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Boolean f32200e;

    public o(String str, String str2, String str3, Boolean bool, Boolean bool2) {
        this.f32197a = str;
        this.b = str2;
        this.f32198c = str3;
        this.f32199d = bool;
        this.f32200e = bool2;
    }

    @Override // androidx.core.view.b
    public final void onInitializeAccessibilityNodeInfo(View view, androidx.core.view.accessibility.e eVar) {
        view.getClass();
        super.onInitializeAccessibilityNodeInfo(view, eVar);
        String str = this.f32197a;
        if (str != null) {
            eVar.n(str);
        }
        String str2 = this.b;
        if (str2 != null) {
            eVar.b(new androidx.core.view.accessibility.b(16, str2));
        }
        String str3 = this.f32198c;
        if (str3 != null) {
            eVar.w(str3);
        }
        Boolean bool = this.f32199d;
        if (bool != null) {
            eVar.z(bool.booleanValue());
        }
        Boolean bool2 = this.f32200e;
        if (bool2 != null) {
            eVar.s(bool2.booleanValue());
        }
    }
}
