package com.moengage.pushbase.model;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24766a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24767c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f24768d;

    public e(String str, String str2, String str3, int i2) {
        this.f24766a = i2;
        switch (i2) {
            case 1:
                androidx.compose.ui.unit.a.u(str, str2, str3);
                this.b = str;
                this.f24767c = str2;
                this.f24768d = str3;
                break;
            case 2:
                str.getClass();
                str2.getClass();
                this.b = str;
                this.f24767c = str2;
                this.f24768d = str3;
                break;
            default:
                androidx.compose.ui.unit.a.u(str, str2, str3);
                this.b = str;
                this.f24767c = str2;
                this.f24768d = str3;
                break;
        }
    }

    public String toString() {
        switch (this.f24766a) {
            case 0:
                StringBuilder sb = new StringBuilder("NotificationText(title='");
                sb.append(this.b);
                sb.append("', message='");
                sb.append(this.f24767c);
                sb.append("', summary='");
                return l.v(sb, this.f24768d, "')");
            case 1:
                StringBuilder sb2 = new StringBuilder("DefaultText(title='");
                sb2.append(this.b);
                sb2.append("', message='");
                sb2.append(this.f24767c);
                sb2.append("', summary='");
                return l.v(sb2, this.f24768d, "')");
            default:
                return super.toString();
        }
    }
}
