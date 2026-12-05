package kotlinx.serialization.properties;

import com.facebook.appevents.f;
import com.google.android.gms.common.api.internal.e0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.h;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends androidx.compose.ui.modifier.b {
    public final e0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f88715c;

    public b(a aVar) {
        super(2);
        this.b = aVar.f88714a;
        this.f88715c = new LinkedHashMap();
    }

    @Override // androidx.compose.ui.modifier.b
    public final void N(Object obj, SerialDescriptor serialDescriptor, int i2) {
        String str = (String) obj;
        str.getClass();
        serialDescriptor.getClass();
        String strF = serialDescriptor.f(i2);
        strF.getClass();
        this.f88715c.put(str, strF.toString());
    }

    @Override // androidx.compose.ui.modifier.b
    public final void S(Object obj) {
        ((String) obj).getClass();
    }

    @Override // androidx.compose.ui.modifier.b
    public final void V(Object obj, Object obj2) {
        String str = (String) obj;
        str.getClass();
        obj2.getClass();
        this.f88715c.put(str, obj2.toString());
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final e0 a() {
        return this.b;
    }

    @Override // androidx.compose.ui.modifier.b, kotlinx.serialization.encoding.Encoder
    public final void e(h hVar, Object obj) {
        hVar.getClass();
        if (!(hVar instanceof kotlinx.serialization.internal.b)) {
            hVar.serialize(this, obj);
            return;
        }
        obj.getClass();
        h hVarP = f.p((kotlinx.serialization.internal.b) hVar, this, obj);
        String str = (String) CollectionsKt.d0((ArrayList) this.f7738a);
        if (str == null) {
            str = "";
        }
        U(H(str, "type"), hVarP.getDescriptor().i());
        hVarP.serialize(this, obj);
    }
}
