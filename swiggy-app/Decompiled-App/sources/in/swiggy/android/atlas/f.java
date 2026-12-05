package in.swiggy.android.atlas;

import androidx.compose.runtime.w2;
import com.google.android.gms.maps.model.CameraPosition;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30476a;
    public final /* synthetic */ com.google.maps.android.compose.c b;

    public /* synthetic */ f(com.google.maps.android.compose.c cVar, int i2) {
        this.f30476a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f30476a;
        com.google.maps.android.compose.c cVar = this.b;
        switch (i2) {
            case 0:
                Boolean bool = (Boolean) ((w2) cVar.f23398a).getValue();
                bool.booleanValue();
                return bool;
            default:
                return (CameraPosition) ((w2) cVar.f23399c).getValue();
        }
    }
}
