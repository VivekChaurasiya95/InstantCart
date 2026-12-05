package androidx.core.provider;

import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.m;
import com.google.android.gms.common.api.internal.c0;
import com.google.android.material.datepicker.MaterialCalendar;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9808a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f9809c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(androidx.emoji2.text.g gVar, int i2) {
        this(Arrays.asList(gVar), i2, (Throwable) null);
        this.f9808a = 1;
        in.swiggy.android.feature.logout.a.n(gVar, "initCallback cannot be null");
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f9808a;
        Object obj = this.f9809c;
        switch (i2) {
            case 0:
                int i3 = this.b;
                in.swiggy.android.feature.logout.a aVar = (in.swiggy.android.feature.logout.a) ((i.c) obj).b;
                if (aVar != null) {
                    aVar.O(i3);
                }
                break;
            case 1:
                ArrayList arrayList = (ArrayList) obj;
                int size = arrayList.size();
                int i4 = 0;
                if (this.b == 1) {
                    while (i4 < size) {
                        ((androidx.emoji2.text.g) arrayList.get(i4)).b();
                        i4++;
                    }
                } else {
                    while (i4 < size) {
                        ((androidx.emoji2.text.g) arrayList.get(i4)).a();
                        i4++;
                    }
                }
                break;
            case 2:
                ((RecyclerView) obj).y0(this.b);
                break;
            case 3:
                ((c0) obj).b(this.b);
                break;
            case 4:
                ((MaterialCalendar) obj).V.y0(this.b);
                break;
            default:
                ((com.google.android.material.slider.c) obj).f22391g.o(this.b, 4);
                break;
        }
    }

    public a(int i2, m mVar) {
        this.f9808a = 2;
        this.b = i2;
        this.f9809c = mVar;
    }

    public /* synthetic */ a(Object obj, int i2, int i3) {
        this.f9808a = i3;
        this.f9809c = obj;
        this.b = i2;
    }

    public a(List list, int i2, Throwable th) {
        this.f9808a = 1;
        in.swiggy.android.feature.logout.a.n(list, "initCallbacks cannot be null");
        this.f9809c = new ArrayList(list);
        this.b = i2;
    }

    public a(com.google.android.material.slider.c cVar) {
        this.f9808a = 5;
        this.f9809c = cVar;
        this.b = -1;
    }
}
