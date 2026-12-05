package in.swiggy.android.mndutils.model;

import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f57193a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        a aVar = new a();
        f57193a = aVar;
        l1 l1Var = new l1("in.swiggy.android.mndutils.model.FtuePopupDataItem", aVar, 2);
        l1Var.k(EntityTileTextContainer.TITLE, true);
        l1Var.k("icon", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{com.facebook.appevents.j.x(z1.f88597a), com.facebook.appevents.j.x(o0.f88561a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        String str = null;
        Integer num = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                str = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str);
                i2 |= 1;
            } else {
                if (iO != 1) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                num = (Integer) aVarB.n(serialDescriptor, 1, o0.f88561a, num);
                i2 |= 2;
            }
        }
        aVarB.c(serialDescriptor);
        return new FtuePopupDataItem(i2, num, str);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        FtuePopupDataItem ftuePopupDataItem = (FtuePopupDataItem) obj;
        ftuePopupDataItem.getClass();
        Integer num = ftuePopupDataItem.b;
        String str = ftuePopupDataItem.f57185a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || str != null) {
            bVarB.i(serialDescriptor, 0, z1.f88597a, str);
        }
        if (bVarB.o(serialDescriptor) || num != null) {
            bVarB.i(serialDescriptor, 1, o0.f88561a, num);
        }
        bVarB.c(serialDescriptor);
    }
}
