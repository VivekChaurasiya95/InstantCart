package in.swiggy.android.dash.binding;

import com.google.android.gms.maps.g;
import com.google.android.gms.maps.i;
import in.swiggy.android.dash.fragment.MapDataBindingFragment;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40764a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.f40764a = i2;
        this.b = obj;
    }

    @Override // com.google.android.gms.maps.i
    public final void a(g gVar) {
        int i2 = this.f40764a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((Function1) obj).invoke(gVar);
                break;
            default:
                ((MapDataBindingFragment) obj).x1(gVar);
                break;
        }
    }
}
