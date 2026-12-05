package com.moengage.sdk.debugger;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24857a;
    public final /* synthetic */ MoEDebuggerActivity b;

    public /* synthetic */ a(MoEDebuggerActivity moEDebuggerActivity, int i2) {
        this.f24857a = i2;
        this.b = moEDebuggerActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24857a;
        MoEDebuggerActivity moEDebuggerActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = MoEDebuggerActivity.z;
                return l.v(new StringBuilder(), moEDebuggerActivity.f24852i, " onOptionsItemSelected(): ");
            case 1:
                int i4 = MoEDebuggerActivity.z;
                return l.v(new StringBuilder(), moEDebuggerActivity.f24852i, " initUIElements(): ");
            case 2:
                int i5 = MoEDebuggerActivity.z;
                return moEDebuggerActivity.f24852i + " onCreate(): " + moEDebuggerActivity.getIntent().getData();
            case 3:
                int i6 = MoEDebuggerActivity.z;
                return l.v(new StringBuilder(), moEDebuggerActivity.f24852i, " onCreate(): SDK instance not found.");
            case 4:
                int i7 = MoEDebuggerActivity.z;
                return l.v(new StringBuilder(), moEDebuggerActivity.f24852i, " onCreate(): ");
            case 5:
                int i8 = MoEDebuggerActivity.z;
                return l.v(new StringBuilder(), moEDebuggerActivity.f24852i, " initViewModel(): ");
            default:
                int i9 = MoEDebuggerActivity.z;
                return l.v(new StringBuilder(), moEDebuggerActivity.f24852i, " initStaticViewData(): ");
        }
    }
}
