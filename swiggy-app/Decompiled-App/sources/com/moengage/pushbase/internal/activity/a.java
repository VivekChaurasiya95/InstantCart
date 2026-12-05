package com.moengage.pushbase.internal.activity;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24677a;
    public final /* synthetic */ PermissionActivity b;

    public /* synthetic */ a(PermissionActivity permissionActivity, int i2) {
        this.f24677a = i2;
        this.b = permissionActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        StringBuilder sb;
        String str;
        String str2;
        int i2 = this.f24677a;
        PermissionActivity permissionActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = PermissionActivity.f24674k;
                sb = new StringBuilder();
                str = permissionActivity.f24675i;
                str2 = " onCreate() : ";
                break;
            case 1:
                int i4 = PermissionActivity.f24674k;
                sb = new StringBuilder();
                str = permissionActivity.f24675i;
                str2 = " requestNotificationPermission() : Requesting permission";
                break;
            case 2:
                int i5 = PermissionActivity.f24674k;
                sb = new StringBuilder();
                str = permissionActivity.f24675i;
                str2 = " requestNotificationPermission() : ";
                break;
            case 3:
                int i6 = PermissionActivity.f24674k;
                sb = new StringBuilder();
                str = permissionActivity.f24675i;
                str2 = " onResume() : ";
                break;
            case 4:
                int i7 = PermissionActivity.f24674k;
                sb = new StringBuilder();
                str = permissionActivity.f24675i;
                str2 = " onStart() : ";
                break;
            case 5:
                int i8 = PermissionActivity.f24674k;
                sb = new StringBuilder();
                str = permissionActivity.f24675i;
                str2 = " onStop() : ";
                break;
            case 6:
                int i9 = PermissionActivity.f24674k;
                sb = new StringBuilder();
                str = permissionActivity.f24675i;
                str2 = " onPause() : ";
                break;
            case 7:
                int i10 = PermissionActivity.f24674k;
                sb = new StringBuilder();
                str = permissionActivity.f24675i;
                str2 = " requestNotificationPermissionLauncher : Permission Granted.";
                break;
            case 8:
                int i11 = PermissionActivity.f24674k;
                sb = new StringBuilder();
                str = permissionActivity.f24675i;
                str2 = " requestNotificationPermissionLauncher : Permission Denied.";
                break;
            case 9:
                int i12 = PermissionActivity.f24674k;
                sb = new StringBuilder();
                str = permissionActivity.f24675i;
                str2 = " requestNotificationPermissionLauncher : Finishing activity.";
                break;
            default:
                int i13 = PermissionActivity.f24674k;
                sb = new StringBuilder();
                str = permissionActivity.f24675i;
                str2 = " () : ";
                break;
        }
        return l.v(sb, str, str2);
    }
}
