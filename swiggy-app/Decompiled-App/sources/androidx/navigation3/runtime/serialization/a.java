package androidx.navigation3.runtime.serialization;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.navigation3.runtime.f;
import com.facebook.internal.x;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.k;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.d;
import kotlinx.serialization.internal.e;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11136a;
    public final KSerializer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f11137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final KSerializer f11138d;

    public a(KSerializer kSerializer, int i2) {
        this.f11136a = i2;
        switch (i2) {
            case 1:
                kSerializer.getClass();
                this.b = kSerializer;
                e eVar = new e(kSerializer, 0);
                this.f11138d = eVar;
                this.f11137c = x.j("androidx.compose.runtime.SnapshotStateList", (d) eVar.f88517c);
                break;
            default:
                this.b = kSerializer;
                a aVar = new a(kSerializer, 1);
                this.f11138d = aVar;
                this.f11137c = x.j("androidx.navigation3.runtime.NavBackStack", aVar.f11137c);
                break;
        }
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        int i2 = this.f11136a;
        KSerializer kSerializer = this.f11138d;
        switch (i2) {
            case 0:
                return new f((SnapshotStateList) decoder.D((a) kSerializer));
            default:
                List list = (List) decoder.D((e) kSerializer);
                SnapshotStateList snapshotStateList = new SnapshotStateList();
                snapshotStateList.addAll(CollectionsKt.E0(list));
                return snapshotStateList;
        }
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        switch (this.f11136a) {
            case 0:
                break;
        }
        return this.f11137c;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        int i2 = this.f11136a;
        KSerializer kSerializer = this.f11138d;
        switch (i2) {
            case 0:
                encoder.e((a) kSerializer, ((f) obj).f11132a);
                break;
            default:
                SnapshotStateList snapshotStateList = (SnapshotStateList) obj;
                snapshotStateList.getClass();
                encoder.e((e) kSerializer, snapshotStateList);
                break;
        }
    }
}
