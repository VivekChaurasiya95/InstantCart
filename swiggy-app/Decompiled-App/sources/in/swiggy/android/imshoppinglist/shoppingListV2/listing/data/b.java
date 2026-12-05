package in.swiggy.android.imshoppinglist.shoppingListV2.listing.data;

import com.facebook.appevents.j;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Lazy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.h;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f53093a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        b bVar = new b();
        f53093a = bVar;
        l1 l1Var = new l1("in.swiggy.android.imshoppinglist.shoppingListV2.listing.data.UpdateShoppingListModel", bVar, 3);
        l1Var.k("listId", true);
        l1Var.k(FirebaseAnalytics.Param.ITEMS, false);
        l1Var.k("listNameSuggestions", true);
        descriptor = l1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArr = UpdateShoppingListModel.f53088d;
        return new KSerializer[]{j.x(z1.f88597a), lazyArr[1].getF87262a(), j.x((KSerializer) lazyArr[2].getF87262a())};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Lazy[] lazyArr = UpdateShoppingListModel.f53088d;
        boolean z = true;
        int i2 = 0;
        String str = null;
        List list = null;
        List list2 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            if (iO == -1) {
                z = false;
            } else if (iO == 0) {
                str = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str);
                i2 |= 1;
            } else if (iO == 1) {
                list = (List) aVarB.x(serialDescriptor, 1, (kotlinx.serialization.b) lazyArr[1].getF87262a(), list);
                i2 |= 2;
            } else {
                if (iO != 2) {
                    com.google.gson.internal.c.f(iO);
                    return null;
                }
                list2 = (List) aVarB.n(serialDescriptor, 2, (kotlinx.serialization.b) lazyArr[2].getF87262a(), list2);
                i2 |= 4;
            }
        }
        aVarB.c(serialDescriptor);
        return new UpdateShoppingListModel(i2, str, list, list2);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        UpdateShoppingListModel updateShoppingListModel = (UpdateShoppingListModel) obj;
        updateShoppingListModel.getClass();
        String str = updateShoppingListModel.f53089a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        Lazy[] lazyArr = UpdateShoppingListModel.f53088d;
        if (bVarB.o(serialDescriptor) || str != null) {
            bVarB.i(serialDescriptor, 0, z1.f88597a, str);
        }
        h hVar = (h) lazyArr[1].getF87262a();
        List list = updateShoppingListModel.b;
        List list2 = updateShoppingListModel.f53090c;
        bVarB.C(serialDescriptor, 1, hVar, list);
        if (bVarB.o(serialDescriptor) || list2 != null) {
            bVarB.i(serialDescriptor, 2, (h) lazyArr[2].getF87262a(), list2);
        }
        bVarB.c(serialDescriptor);
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] typeParametersSerializers() {
        return m1.f88555a;
    }
}
