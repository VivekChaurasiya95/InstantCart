package in.swiggy.android.tejas.network.retrofit.utils;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    @NotNull
    private final String additionalData;

    @NotNull
    private final RequestEvents event;
    private final long relativeTime;

    public a(RequestEvents requestEvents, long j2, String str) {
        requestEvents.getClass();
        str.getClass();
        this.event = requestEvents;
        this.relativeTime = j2;
        this.additionalData = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.event == aVar.event && this.relativeTime == aVar.relativeTime && Intrinsics.e(this.additionalData, aVar.additionalData);
    }

    public final int hashCode() {
        return this.additionalData.hashCode() + l.c(this.event.hashCode() * 31, 31, this.relativeTime);
    }

    public final String toString() {
        String str = this.relativeTime + " -> " + this.event.getStringName();
        return !StringsKt.T(this.additionalData) ? w.m(str, " : ", this.additionalData) : str;
    }
}
