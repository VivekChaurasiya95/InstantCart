package in.swiggy.swiggy.mxn_kit.dineout;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f85385a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f85386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f85387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f85388e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f85389f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f85390g;

    public a(String str, String str2, String str3, String str4, long j2, long j3, String str5) {
        str2.getClass();
        str3.getClass();
        this.f85385a = str;
        this.b = str2;
        this.f85386c = str3;
        this.f85387d = str4;
        this.f85388e = j2;
        this.f85389f = j3;
        this.f85390g = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f85385a.equals(aVar.f85385a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f85386c, aVar.f85386c) && this.f85387d.equals(aVar.f85387d) && this.f85388e == aVar.f85388e && this.f85389f == aVar.f85389f && this.f85390g.equals(aVar.f85390g);
    }

    public final int hashCode() {
        return this.f85390g.hashCode() + l.c(l.c(w.b(w.b(w.b(this.f85385a.hashCode() * 31, 31, this.b), 31, this.f85386c), 31, this.f85387d), 31, this.f85388e), 31, this.f85389f);
    }

    public final String toString() {
        StringBuilder sbW = w.w("MessageMetaData(chatId=", this.f85385a, ", messageId=", this.b, ", parentMessageId=");
        androidx.compose.ui.unit.a.z(sbW, this.f85386c, ", message=", this.f85387d, ", messageTimestamp=");
        sbW.append(this.f85388e);
        l.C(this.f85389f, ", responseTime=", ", entrySource=", sbW);
        return l.v(sbW, this.f85390g, ")");
    }
}
