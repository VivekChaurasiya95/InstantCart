package in.swiggy.android.commonsui.view.illustration;

import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f32839a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        a aVar = new a();
        f32839a = aVar;
        l1 l1Var = new l1("in.swiggy.android.commonsui.view.illustration.ActionCtaData", aVar, 3);
        l1Var.k(EntityTileTextContainer.TITLE, false);
        l1Var.k("action", false);
        l1Var.k("callback", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = c.f32840d;
        z1 z1Var = z1.f88597a;
        return new KSerializer[]{com.facebook.appevents.j.x(z1Var), com.facebook.appevents.j.x(z1Var), lazyArr[2].getF87262a()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = c.f32840d;
        boolean z = true;
        int i2 = 0;
        String str = null;
        String str2 = null;
        Function0 function0 = null;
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
            } else {
                if (iO != 2) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                function0 = (Function0) aVarB.x(serialDescriptor, 2, (kotlinx.serialization.b) lazyArr[2].getF87262a(), function0);
                i2 |= 4;
            }
        }
        aVarB.c(serialDescriptor);
        return new c(i2, str, str2, function0);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = c.f32840d;
        z1 z1Var = z1.f88597a;
        bVarB.i(serialDescriptor, 0, z1Var, cVar.f32841a);
        bVarB.i(serialDescriptor, 1, z1Var, cVar.b);
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(cVar.f32842c, new in.swiggy.android.clusterwidget.themedrop.a(26))) {
            bVarB.C(serialDescriptor, 2, (kotlinx.serialization.h) lazyArr[2].getF87262a(), cVar.f32842c);
        }
        bVarB.c(serialDescriptor);
    }
}
