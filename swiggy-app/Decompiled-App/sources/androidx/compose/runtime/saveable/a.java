package androidx.compose.runtime.saveable;

import android.content.Context;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6664a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f6666d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6667e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6668f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Serializable f6669g;

    public /* synthetic */ a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Serializable serializable, int i2) {
        this.f6664a = i2;
        this.b = obj;
        this.f6665c = obj2;
        this.f6666d = obj3;
        this.f6667e = obj4;
        this.f6668f = obj5;
        this.f6669g = serializable;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z;
        int i2 = this.f6664a;
        Object obj = this.f6669g;
        Object obj2 = this.f6668f;
        Object obj3 = this.f6667e;
        Object obj4 = this.f6666d;
        Object obj5 = this.f6665c;
        Object obj6 = this.b;
        switch (i2) {
            case 0:
                b bVar = (b) obj6;
                j jVar = (j) obj5;
                f fVar = (f) obj4;
                String str = (String) obj3;
                Object[] objArr = (Object[]) obj;
                boolean z2 = true;
                if (bVar.b != fVar) {
                    bVar.b = fVar;
                    z = true;
                } else {
                    z = false;
                }
                if (Intrinsics.e(bVar.f6671c, str)) {
                    z2 = z;
                } else {
                    bVar.f6671c = str;
                }
                bVar.f6670a = jVar;
                bVar.f6672d = obj2;
                bVar.f6673e = objArr;
                e eVar = bVar.f6674f;
                if (eVar != null && z2) {
                    ((com.facebook.applinks.c) eVar).m();
                    bVar.f6674f = null;
                    bVar.a();
                }
                break;
            default:
                ((com.moengage.core.internal.data.userattributes.h) obj6).f((Context) obj5, (com.moengage.core.internal.model.d) ((Ref$ObjectRef) obj).f87429a, (com.moengage.core.internal.model.i) obj4, (com.moengage.core.internal.model.database.entity.a) obj3, (com.moengage.core.internal.model.database.entity.a) obj2);
                break;
        }
        return Unit.f87273a;
    }
}
