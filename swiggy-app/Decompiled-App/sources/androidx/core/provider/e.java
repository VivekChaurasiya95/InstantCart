package androidx.core.provider;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9820a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f9821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f9822d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f9823e;

    public /* synthetic */ e(String str, Context context, Object obj, int i2, int i3) {
        this.f9820a = i3;
        this.b = str;
        this.f9821c = context;
        this.f9823e = obj;
        this.f9822d = i2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2 = this.f9820a;
        int i3 = this.f9822d;
        Object obj = this.f9823e;
        Context context = this.f9821c;
        String str = this.b;
        switch (i2) {
            case 0:
                Object[] objArr = {(d) obj};
                ArrayList arrayList = new ArrayList(1);
                Object obj2 = objArr[0];
                Objects.requireNonNull(obj2);
                arrayList.add(obj2);
                return g.b(str, context, Collections.unmodifiableList(arrayList), i3);
            default:
                try {
                    return g.b(str, context, (List) obj, i3);
                } catch (Throwable unused) {
                    return new f(-3);
                }
        }
    }
}
