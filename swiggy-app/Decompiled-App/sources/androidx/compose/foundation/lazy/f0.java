package androidx.compose.foundation.lazy;

import androidx.compose.ui.layout.a1;
import java.util.Map;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes3.dex */
public final class f0 implements a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3773a;
    public final Map b;

    public f0(int i2) {
        this.f3773a = i2;
        switch (i2) {
            case 1:
                this.b = p0.c();
                break;
            case 2:
                this.b = p0.c();
                break;
            default:
                this.b = p0.c();
                break;
        }
    }

    @Override // androidx.compose.ui.layout.a1
    public final Map a() {
        switch (this.f3773a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.b;
    }

    @Override // androidx.compose.ui.layout.a1
    public final void b() {
        int i2 = this.f3773a;
    }

    @Override // androidx.compose.ui.layout.a1
    public final int getHeight() {
        switch (this.f3773a) {
        }
        return 0;
    }

    @Override // androidx.compose.ui.layout.a1
    public final int getWidth() {
        switch (this.f3773a) {
        }
        return 0;
    }

    private final void d() {
    }

    private final void e() {
    }

    private final void f() {
    }
}
