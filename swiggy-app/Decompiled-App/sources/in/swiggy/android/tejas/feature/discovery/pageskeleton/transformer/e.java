package in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer;

import in.swiggy.android.tejas.feature.discovery.pageskeleton.model.DineoutScenesXP;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    public static final a Companion = new a(0);

    @NotNull
    public static final String SCENES_REVAMP_ENABLED = "scenesRevampEnabled";

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        String str = (String) obj;
        str.getClass();
        return str.equals(SCENES_REVAMP_ENABLED) ? DineoutScenesXP.SCENES_REVAMP_ENABLED : DineoutScenesXP.INVALID;
    }

    public static final class a {
        public /* synthetic */ a(int i2) {
            this();
        }

        private a() {
        }
    }
}
