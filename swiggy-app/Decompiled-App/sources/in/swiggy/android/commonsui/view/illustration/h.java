package in.swiggy.android.commonsui.view.illustration;

import java.util.List;
import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f32847a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        h hVar = new h();
        f32847a = hVar;
        l1 l1Var = new l1("in.swiggy.android.commonsui.view.illustration.ErrorPagesData", hVar, 2);
        l1Var.k("templates", false);
        l1Var.k("errorMessages", false);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = j.f32848c;
        return new KSerializer[]{com.facebook.appevents.j.x((KSerializer) lazyArr[0].getF87262a()), com.facebook.appevents.j.x((KSerializer) lazyArr[1].getF87262a())};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = j.f32848c;
        boolean z = true;
        int i2 = 0;
        List list = null;
        List list2 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                list = (List) aVarB.n(serialDescriptor, 0, (kotlinx.serialization.b) lazyArr[0].getF87262a(), list);
                i2 |= 1;
            } else {
                if (iO != 1) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                list2 = (List) aVarB.n(serialDescriptor, 1, (kotlinx.serialization.b) lazyArr[1].getF87262a(), list2);
                i2 |= 2;
            }
        }
        aVarB.c(serialDescriptor);
        return new j(i2, list, list2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        j jVar = (j) obj;
        jVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = j.f32848c;
        bVarB.i(serialDescriptor, 0, (kotlinx.serialization.h) lazyArr[0].getF87262a(), jVar.f32849a);
        bVarB.i(serialDescriptor, 1, (kotlinx.serialization.h) lazyArr[1].getF87262a(), jVar.b);
        bVarB.c(serialDescriptor);
    }
}
