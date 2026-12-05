package in.swiggy.android.nux.loginsignup;

import io.michaelrocks.paranoid.DeobfuscatorHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class m {

    @NotNull
    public static final l Companion = new l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f60720a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f60721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f60722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f60723e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f60724f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f60725g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f60726h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f60727i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p f60728j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final y f60729k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final y f60730l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final y f60731m;

    public /* synthetic */ m(int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, p pVar, y yVar, y yVar2, y yVar3) {
        if (8191 != (i2 & DeobfuscatorHelper.MAX_CHUNK_LENGTH)) {
            a2.b(i2, DeobfuscatorHelper.MAX_CHUNK_LENGTH, k.f60719a.getDescriptor());
            throw null;
        }
        this.f60720a = str;
        this.b = str2;
        this.f60721c = str3;
        this.f60722d = str4;
        this.f60723e = str5;
        this.f60724f = str6;
        this.f60725g = str7;
        this.f60726h = str8;
        this.f60727i = str9;
        this.f60728j = pVar;
        this.f60729k = yVar;
        this.f60730l = yVar2;
        this.f60731m = yVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f60720a, mVar.f60720a) && Intrinsics.e(this.b, mVar.b) && Intrinsics.e(this.f60721c, mVar.f60721c) && Intrinsics.e(this.f60722d, mVar.f60722d) && Intrinsics.e(this.f60723e, mVar.f60723e) && Intrinsics.e(this.f60724f, mVar.f60724f) && Intrinsics.e(this.f60725g, mVar.f60725g) && Intrinsics.e(this.f60726h, mVar.f60726h) && Intrinsics.e(this.f60727i, mVar.f60727i) && Intrinsics.e(this.f60728j, mVar.f60728j) && Intrinsics.e(this.f60729k, mVar.f60729k) && Intrinsics.e(this.f60730l, mVar.f60730l) && Intrinsics.e(this.f60731m, mVar.f60731m);
    }

    public final int hashCode() {
        return this.f60731m.hashCode() + ((this.f60730l.hashCode() + ((this.f60729k.hashCode() + ((this.f60728j.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(this.f60720a.hashCode() * 31, 31, this.b), 31, this.f60721c), 31, this.f60722d), 31, this.f60723e), 31, this.f60724f), 31, this.f60725g), 31, this.f60726h), 31, this.f60727i)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("OtpScreen(progressText=", this.f60720a, ", title=", this.b, ", subtitlePrefix=");
        androidx.compose.ui.unit.a.z(sbW, this.f60721c, ", timerPrefix=", this.f60722d, ", callVerificationProgressMessage=");
        androidx.compose.ui.unit.a.z(sbW, this.f60723e, ", smsButton=", this.f60724f, ", callButton=");
        androidx.compose.ui.unit.a.z(sbW, this.f60725g, ", smsSentMessage=", this.f60726h, ", callInitiatedMessage=");
        sbW.append(this.f60727i);
        sbW.append(", errorMessages=");
        sbW.append(this.f60728j);
        sbW.append(", otpVerifyProgress=");
        sbW.append(this.f60729k);
        sbW.append(", smsRetryProgress=");
        sbW.append(this.f60730l);
        sbW.append(", callRetryProgress=");
        sbW.append(this.f60731m);
        sbW.append(")");
        return sbW.toString();
    }
}
