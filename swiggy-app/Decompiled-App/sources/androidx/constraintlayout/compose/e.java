package androidx.constraintlayout.compose;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f8916a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f8917c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(Object obj, int i2, ArrayList arrayList, int i3) {
        this(i2, arrayList);
        switch (i3) {
            case 1:
                this(i2, arrayList);
                this.f8917c = obj;
                break;
            default:
                this.f8917c = obj;
                break;
        }
    }

    public /* synthetic */ e(int i2, ArrayList arrayList) {
        this.f8916a = arrayList;
        this.b = i2;
    }
}
