package in.swiggy.android.commonsui.view.illustration;

import com.payu.threeDS2.constants.PayU3DS2Constants;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.List;
import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f32850a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        k kVar = new k();
        f32850a = kVar;
        l1 l1Var = new l1("in.swiggy.android.commonsui.view.illustration.ErrorTemplateData", kVar, 5);
        l1Var.k(PayU3DS2Constants.KEY, false);
        l1Var.k(EntityTileTextContainer.TITLE, false);
        l1Var.k("message", false);
        l1Var.k("creative_id", false);
        l1Var.k("action_ctas", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = m.f32851f;
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x((KSerializer) lazyArr[4].getF87262a())};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = m.f32851f;
        boolean z = true;
        int i2 = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        List list = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                str = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str);
                i2 |= 1;
            } else if (iO == 1) {
                str2 = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str2);
                i2 |= 2;
            } else if (iO == 2) {
                str3 = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str3);
                i2 |= 4;
            } else if (iO == 3) {
                str4 = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str4);
                i2 |= 8;
            } else {
                if (iO != 4) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                list = (List) aVarB.n(serialDescriptor, 4, (kotlinx.serialization.b) lazyArr[4].getF87262a(), list);
                i2 |= 16;
            }
        }
        aVarB.c(serialDescriptor);
        return new m(i2, str, str2, str3, str4, list);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        m mVar = (m) obj;
        mVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = m.f32851f;
        z1 z1Var = z1.f88597a;
        bVarB.i(serialDescriptor, 0, z1Var, mVar.f32852a);
        bVarB.i(serialDescriptor, 1, z1Var, mVar.b);
        bVarB.i(serialDescriptor, 2, z1Var, mVar.f32853c);
        bVarB.i(serialDescriptor, 3, z1Var, mVar.f32854d);
        bVarB.i(serialDescriptor, 4, (kotlinx.serialization.h) lazyArr[4].getF87262a(), mVar.f32855e);
        bVarB.c(serialDescriptor);
    }
}
