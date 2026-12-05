package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes5.dex */
public final class i5 extends EnumAdapter {
    @Override // com.squareup.wire.EnumAdapter
    public final WireEnum fromValue(int i2) {
        ProtoAdapter<Cta.CtaMeta.CtaPresentation> protoAdapter = Cta.CtaMeta.CtaPresentation.ADAPTER;
        if (i2 != 0) {
            return i2 != 1 ? new Cta.CtaMeta.CtaPresentation.Unrecognized(i2) : Cta.CtaMeta.CtaPresentation.CTA_PRESENTATION_INLINE_TEXT.INSTANCE;
        }
        return Cta.CtaMeta.CtaPresentation.CTA_PRESENTATION_INVALID.INSTANCE;
    }
}
