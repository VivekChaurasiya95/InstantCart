package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class f0 implements Iterator, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9904a;
    public Iterator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f9905c;

    public f0(kotlin.sequences.u uVar) {
        this.f9904a = 1;
        this.f9905c = uVar;
        this.b = uVar.f87531a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f9904a) {
            case 0:
                break;
        }
        return this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.f9904a;
        Object obj = this.f9905c;
        switch (i2) {
            case 0:
                Object next = this.b.next();
                ArrayList arrayList = (ArrayList) obj;
                View view = (View) next;
                ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                b1 b1Var = viewGroup != null ? new b1(viewGroup) : null;
                if (b1Var == null || !b1Var.hasNext()) {
                    while (!this.b.hasNext() && !arrayList.isEmpty()) {
                        this.b = (Iterator) CollectionsKt.c0(arrayList);
                        kotlin.collections.f0.C(arrayList);
                    }
                } else {
                    arrayList.add(this.b);
                    this.b = b1Var;
                }
                return next;
            default:
                return ((kotlin.sequences.u) obj).b.invoke(this.b.next());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f9904a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public f0(b1 b1Var) {
        this.f9904a = 0;
        this.f9905c = new ArrayList();
        this.b = b1Var;
    }
}
