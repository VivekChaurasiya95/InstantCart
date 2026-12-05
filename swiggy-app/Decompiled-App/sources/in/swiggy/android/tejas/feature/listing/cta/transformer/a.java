package in.swiggy.android.tejas.feature.listing.cta.transformer;

import com.swiggy.gandalf.widgets.v2.Action;
import com.swiggy.gandalf.widgets.v2.ContainerStyle;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.CtaBehaviour;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.events.grid.transformers.ContainerStyleV2Transformer;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.restaurant.model.ActionType;
import in.swiggy.android.tejas.feature.restaurant.model.CtaBehaviourType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c containerStyleV2Transformer;

    @NotNull
    private final c ctaTransformer;

    public a(c cVar, ContainerStyleV2Transformer containerStyleV2Transformer) {
        cVar.getClass();
        this.ctaTransformer = cVar;
        this.containerStyleV2Transformer = containerStyleV2Transformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ActionType actionType;
        Action action = (Action) obj;
        action.getClass();
        String text = action.getText();
        c cVar = this.ctaTransformer;
        Cta cta = action.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar.transform(cta);
        String sub_text = action.getSub_text();
        CtaBehaviour behaviour = action.getBehaviour();
        CtaBehaviourType ctaBehaviourType = (!Intrinsics.e(behaviour, CtaBehaviour.CTA_BEHAVIOUR_INVALID.INSTANCE) && Intrinsics.e(behaviour, CtaBehaviour.CTA_BEHAVIOUR_ON_SCROLL.INSTANCE)) ? CtaBehaviourType.CTA_BEHAVIOUR_ON_SCROLL : CtaBehaviourType.CTA_BEHAVIOUR_INVALID;
        CtaBehaviourType ctaBehaviourType2 = ctaBehaviourType;
        c cVar2 = this.containerStyleV2Transformer;
        ContainerStyle style = action.getStyle();
        if (style == null) {
            style = new ContainerStyle(0, 0, null, null, null, null, null, null, null, null, null, null, 4095, null);
        }
        ContainerStyleV2 containerStyleV2 = (ContainerStyleV2) cVar2.transform(style);
        com.swiggy.gandalf.widgets.v2.ActionType type = action.getType();
        if (Intrinsics.e(type, com.swiggy.gandalf.widgets.v2.ActionType.ACTION_TYPE_LOGIN.INSTANCE)) {
            actionType = ActionType.ACTION_TYPE_LOGIN;
        } else if (Intrinsics.e(type, com.swiggy.gandalf.widgets.v2.ActionType.ACTION_TYPE_PROCEED.INSTANCE)) {
            actionType = ActionType.ACTION_TYPE_PROCEED;
        } else {
            actionType = (!Intrinsics.e(type, com.swiggy.gandalf.widgets.v2.ActionType.ACTION_TYPE_INVALID.INSTANCE) && Intrinsics.e(type, com.swiggy.gandalf.widgets.v2.ActionType.ACTION_TYPE_VOUCHER_CHECKOUT.INSTANCE)) ? ActionType.ACTION_TYPE_VOUCHER_CHECKOUT : ActionType.ACTION_TYPE_INVALID;
        }
        return new in.swiggy.android.tejas.feature.listing.cta.model.a(new in.swiggy.android.tejas.feature.restaurant.model.a(text, cta2, ctaBehaviourType2, sub_text, containerStyleV2, actionType));
    }
}
