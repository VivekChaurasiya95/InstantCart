package androidx.camera.core.internal.compat.workaround;

import android.media.MediaCodec;
import androidx.camera.camera2.internal.compat.workaround.f;
import androidx.camera.core.g1;
import androidx.camera.core.impl.e;
import com.google.android.exoplayer2.mediacodec.r;
import in.swiggy.android.instamartcommons.fragments.b;
import in.swiggy.android.tejas.feature.address.model.Address;
import java.util.Comparator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1657a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.f1657a = i2;
        this.b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i2 = this.f1657a;
        int i3 = 0;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                e eVar = (e) obj2;
                ((f) obj3).getClass();
                Class cls = ((e) obj).f1441a.f1470j;
                int i4 = cls == MediaCodec.class ? 2 : cls == g1.class ? 0 : 1;
                Class cls2 = eVar.f1441a.f1470j;
                if (cls2 == MediaCodec.class) {
                    i3 = 2;
                } else if (cls2 != g1.class) {
                    i3 = 1;
                }
                return i4 - i3;
            case 1:
                return ((Number) ((Function2) obj3).invoke(obj, obj2)).intValue();
            case 2:
                r rVar = (r) obj3;
                return rVar.f(obj2) - rVar.f(obj);
            case 3:
                return in.swiggy.android.repositories.saveablecontexts.f.h((in.swiggy.android.repositories.saveablecontexts.f) obj3, (Address) obj, (Address) obj2);
            case 4:
                return ((Number) ((b) obj3).invoke(obj, obj2)).intValue();
            case 5:
                return ((Number) ((in.swiggy.android.widget.text.info.widget.compose.b) obj3).invoke(obj, obj2)).intValue();
            case 6:
                return ((Number) ((in.swiggy.grouporder.screens.b) obj3).invoke(obj, obj2)).intValue();
            default:
                for (Function1 function1 : (Function1[]) obj3) {
                    int iB = kotlin.comparisons.a.b((Comparable) function1.invoke(obj), (Comparable) function1.invoke(obj2));
                    if (iB != 0) {
                        return iB;
                    }
                }
                return 0;
        }
    }
}
