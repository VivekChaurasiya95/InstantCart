package com.google.maps.android.compose;

import android.os.RemoteException;
import com.google.android.gms.maps.model.PatternItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class CircleKt$Circle$3$7 extends Lambda implements Function2<e, List<? extends PatternItem>, Unit> {
    public static final CircleKt$Circle$3$7 b = new CircleKt$Circle$3$7(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        e eVar = (e) obj;
        List list = (List) obj2;
        eVar.getClass();
        try {
            eVar.f23404a.f21301a.zzt(list);
            return Unit.f87273a;
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
            return null;
        }
    }
}
