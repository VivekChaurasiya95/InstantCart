package androidx.compose.runtime.external.kotlinx.collections.immutable;

import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c;
import com.facebook.internal.x;
import java.util.List;
import kotlin.collections.f;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f6445a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6446c;

    public a(c cVar, int i2, int i3) {
        this.f6445a = cVar;
        this.b = i2;
        x.A(i2, i3, cVar.size());
        this.f6446c = i3 - i2;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        x.y(i2, this.f6446c);
        return this.f6445a.get(this.b + i2);
    }

    @Override // kotlin.collections.a
    public final int getSize() {
        return this.f6446c;
    }

    @Override // kotlin.collections.f, java.util.List
    public final List subList(int i2, int i3) {
        x.A(i2, i3, this.f6446c);
        int i4 = this.b;
        return new a(this.f6445a, i2 + i4, i4 + i3);
    }
}
