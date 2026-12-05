package in.swiggy.android.tejas.feature.search.request.srp;

import androidx.camera.camera2.internal.l;
import com.facebook.appevents.j;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0087\b\u0018\u0000 \t2\u00020\u0001:\u0002\n\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/feature/search/request/srp/h;", "", "", "selectedTab", "Ljava/lang/String;", "getSelectedTab", "()Ljava/lang/String;", "selectedTabMetaData", "getSelectedTabMetaData", "Companion", "a", "b", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class h {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @SerializedName("query")
    @NotNull
    private final String selectedTab;

    @SerializedName("intent_metadata")
    private final String selectedTabMetaData;

    public static final /* synthetic */ class a implements f0 {

        @NotNull
        public static final a INSTANCE;

        @NotNull
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            l1 l1Var = new l1("in.swiggy.android.tejas.feature.search.request.srp.SelectedBrowsableOption", aVar, 2);
            l1Var.k("selectedTab", false);
            l1Var.k("selectedTabMetaData", true);
            descriptor = l1Var;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.f0
        public final KSerializer[] childSerializers() {
            z1 z1Var = z1.f88597a;
            return new KSerializer[]{z1Var, j.x(z1Var)};
        }

        @Override // kotlinx.serialization.b
        public final Object deserialize(Decoder decoder) {
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
            boolean z = true;
            int i2 = 0;
            String strM = null;
            String str = null;
            while (z) {
                int iO = aVarB.o(serialDescriptor);
                if (iO == -1) {
                    z = false;
                } else if (iO == 0) {
                    strM = aVarB.m(serialDescriptor, 0);
                    i2 |= 1;
                } else {
                    if (iO != 1) {
                        com.google.gson.internal.c.f(iO);
                        return null;
                    }
                    str = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str);
                    i2 |= 2;
                }
            }
            aVarB.c(serialDescriptor);
            return new h(i2, strM, str);
        }

        @Override // kotlinx.serialization.h, kotlinx.serialization.b
        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.h
        public final void serialize(Encoder encoder, Object obj) {
            h hVar = (h) obj;
            hVar.getClass();
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
            h.a(hVar, bVarB, serialDescriptor);
            bVarB.c(serialDescriptor);
        }
    }

    public /* synthetic */ h(int i2, String str, String str2) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, a.INSTANCE.getDescriptor());
            throw null;
        }
        this.selectedTab = str;
        if ((i2 & 2) == 0) {
            this.selectedTabMetaData = null;
        } else {
            this.selectedTabMetaData = str2;
        }
    }

    public static final /* synthetic */ void a(h hVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        bVar.z(serialDescriptor, 0, hVar.selectedTab);
        if (!bVar.o(serialDescriptor) && hVar.selectedTabMetaData == null) {
            return;
        }
        bVar.i(serialDescriptor, 1, z1.f88597a, hVar.selectedTabMetaData);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.selectedTab, hVar.selectedTab) && Intrinsics.e(this.selectedTabMetaData, hVar.selectedTabMetaData);
    }

    public final int hashCode() {
        int iHashCode = this.selectedTab.hashCode() * 31;
        String str = this.selectedTabMetaData;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return l.q("SelectedBrowsableOption(selectedTab=", this.selectedTab, ", selectedTabMetaData=", this.selectedTabMetaData, ")");
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.search.request.srp.h$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return a.INSTANCE;
        }

        private Companion() {
        }
    }

    public h(String str, String str2) {
        this.selectedTab = str;
        this.selectedTabMetaData = str2;
    }
}
