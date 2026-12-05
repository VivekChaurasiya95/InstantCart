package androidx.compose.ui.input.key;

import android.view.KeyEvent;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final KeyEvent f7476a;

    public /* synthetic */ b(KeyEvent keyEvent) {
        this.f7476a = keyEvent;
    }

    public static final /* synthetic */ b a(KeyEvent keyEvent) {
        return new b(keyEvent);
    }

    public final /* synthetic */ KeyEvent b() {
        return this.f7476a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return Intrinsics.e(this.f7476a, ((b) obj).f7476a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f7476a.hashCode();
    }

    public final String toString() {
        return "KeyEvent(nativeKeyEvent=" + this.f7476a + ')';
    }
}
