package com.moengage.core.config;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23925a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f23926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f23927d;

    public /* synthetic */ c(int i2, int i3, int i4, String str, boolean z) {
        if ((i2 & 1) == 0) {
            this.f23925a = -1;
        } else {
            this.f23925a = i3;
        }
        if ((i2 & 2) == 0) {
            this.b = -1;
        } else {
            this.b = i4;
        }
        if ((i2 & 4) == 0) {
            this.f23926c = "MMM dd, hh:mm a";
        } else {
            this.f23926c = str;
        }
        if ((i2 & 8) == 0) {
            this.f23927d = true;
        } else {
            this.f23927d = z;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f23925a == cVar.f23925a && this.b == cVar.b && Intrinsics.e(this.f23926c, cVar.f23926c) && this.f23927d == cVar.f23927d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f23927d) + defpackage.w.b(androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f23925a) * 31, 31), 31, this.f23926c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CardConfig(cardPlaceHolderImage=");
        sb.append(this.f23925a);
        sb.append(", inboxEmptyImage=");
        sb.append(this.b);
        sb.append(", cardsDateFormat=");
        sb.append(this.f23926c);
        sb.append(", isSwipeRefreshEnabled=");
        return androidx.camera.camera2.internal.l.x(sb, this.f23927d, ')');
    }

    public c(int i2, int i3, String str, boolean z) {
        this.f23925a = i2;
        this.b = i3;
        this.f23926c = str;
        this.f23927d = z;
    }
}
