package coil.memory;

import android.text.TextUtils;
import androidx.collection.w;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.internal.measurement.zzb;
import com.google.android.gms.internal.measurement.zzfx;
import com.google.android.gms.measurement.internal.v0;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13296a = 0;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(v0 v0Var) {
        super(20);
        this.b = v0Var;
    }

    @Override // androidx.collection.w
    public Object create(Object obj) {
        zzfx.zzd zzdVar;
        switch (this.f13296a) {
            case 1:
                String str = (String) obj;
                c0.f(str);
                v0 v0Var = (v0) this.b;
                v0Var.z();
                androidx.collection.g gVar = v0Var.f21676i;
                c0.f(str);
                if (TextUtils.isEmpty(str) || (zzdVar = (zzfx.zzd) gVar.get(str)) == null || zzdVar.zza() == 0) {
                    return null;
                }
                if (!gVar.containsKey(str) || gVar.get(str) == null) {
                    v0Var.U(str);
                } else {
                    v0Var.I(str, (zzfx.zzd) gVar.get(str));
                }
                return (zzb) v0Var.f21678k.snapshot().get(str);
            default:
                return super.create(obj);
        }
    }

    @Override // androidx.collection.w
    public void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        switch (this.f13296a) {
            case 0:
                c cVar = (c) obj2;
                ((f) ((in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a) this.b).f73254a).d((MemoryCache$Key) obj, cVar.f13294a, cVar.b, cVar.f13295c);
                break;
            default:
                super.entryRemoved(z, obj, obj2, obj3);
                break;
        }
    }

    @Override // androidx.collection.w
    public int sizeOf(Object obj, Object obj2) {
        switch (this.f13296a) {
            case 0:
                return ((c) obj2).f13295c;
            default:
                return super.sizeOf(obj, obj2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(int i2, in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar) {
        super(i2);
        this.b = aVar;
    }
}
