package com.swiggy.android.dw.renderer.view.ui.extensions;

import android.view.View;
import androidx.core.view.accessibility.e;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends androidx.core.view.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25729a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f25730c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f25731d;

    public /* synthetic */ a(String str, String str2, String str3, int i2) {
        this.f25729a = i2;
        this.b = str;
        this.f25730c = str2;
        this.f25731d = str3;
    }

    @Override // androidx.core.view.b
    public final void onInitializeAccessibilityNodeInfo(View view, e eVar) {
        int i2 = this.f25729a;
        String str = this.f25731d;
        String str2 = this.f25730c;
        String str3 = this.b;
        view.getClass();
        switch (i2) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                if (str3 != null) {
                    eVar.b(new androidx.core.view.accessibility.b(16, str3));
                }
                if (str2 != null) {
                    eVar.w(str2);
                }
                if (str != null) {
                    eVar.r(str);
                }
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(view, eVar);
                if (str3 != null) {
                    eVar.b(new androidx.core.view.accessibility.b(16, str3));
                }
                if (str2 != null) {
                    eVar.w(str2);
                }
                if (str != null) {
                    eVar.r(str);
                }
                break;
        }
    }
}
