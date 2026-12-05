package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.LiteMedia;
import com.swiggy.gandalf.widgets.v2.NBAWidgetV2;
import com.swiggy.gandalf.widgets.v2.SuperButton;
import com.swiggy.gandalf.widgets.v2.TextContentWidget$ContentBlock;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.NBAHeaderData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.NBALiteMediaData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.NBAWidgetV2ActionData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.NBAWidgetV2ItemData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.superbutton.model.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001Bm\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0001\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u0001\u0012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0018R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0018R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0018R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0018R \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0018¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/NBAWidgetV2ItemTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/NBAWidgetV2;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBAWidgetV2ItemData;", "Lcom/swiggy/gandalf/widgets/v2/TextContentWidget$ContentBlock;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBAHeaderData;", "headerTransformer", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "textInfoTransformer", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "ctaTransformer", "Lcom/swiggy/gandalf/widgets/v2/LiteMedia;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBALiteMediaData;", "liteMediaTransformer", "Lcom/swiggy/gandalf/widgets/v2/SuperButton;", "Lin/swiggy/android/tejas/feature/superbutton/model/a;", "superButtonTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/NBAWidgetV2;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBAWidgetV2ItemData;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NBAWidgetV2ItemTransformer implements c {

    @NotNull
    private final c ctaTransformer;

    @NotNull
    private final c headerTransformer;

    @NotNull
    private final c liteMediaTransformer;

    @NotNull
    private final c superButtonTransformer;

    @NotNull
    private final c textInfoTransformer;

    public NBAWidgetV2ItemTransformer(@NotNull c cVar, @NotNull c cVar2, @NotNull c cVar3, @NotNull c cVar4, @NotNull c cVar5) {
        cVar.getClass();
        cVar2.getClass();
        cVar3.getClass();
        cVar4.getClass();
        cVar5.getClass();
        this.headerTransformer = cVar;
        this.textInfoTransformer = cVar2;
        this.ctaTransformer = cVar3;
        this.liteMediaTransformer = cVar4;
        this.superButtonTransformer = cVar5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [in.swiggy.android.tejas.commons.feature.dineout.widgets.model.NBAWidgetV2ActionData] */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.swiggy.gandalf.widgets.v2.TextInfo] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2 */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public NBAWidgetV2ItemData transform(@NotNull NBAWidgetV2 t) {
        t.getClass();
        ?? actionImage = 0;
        actionImage = 0;
        actionImage = 0;
        if (Intrinsics.e(t, new NBAWidgetV2(null, actionImage, null, null, null, null, null, null, 255, null))) {
            return null;
        }
        if (t.getPrimary_button() != null) {
            c cVar = this.superButtonTransformer;
            SuperButton primary_button = t.getPrimary_button();
            if (primary_button == null) {
                primary_button = new SuperButton(null, null, null, null, null, null, null, 127, null);
            }
            a aVar = (a) cVar.transform(primary_button);
            if (aVar != null) {
                actionImage = new NBAWidgetV2ActionData.PrimaryButton(aVar);
            }
        } else if (t.getAction_image() != null) {
            c cVar2 = this.liteMediaTransformer;
            LiteMedia action_image = t.getAction_image();
            if (action_image == null) {
                action_image = new LiteMedia(null, null, null, null, 15, null);
            }
            NBALiteMediaData nBALiteMediaData = (NBALiteMediaData) cVar2.transform(action_image);
            if (nBALiteMediaData != null) {
                actionImage = new NBAWidgetV2ActionData.ActionImage(nBALiteMediaData);
            }
        }
        ?? r10 = actionImage;
        c cVar3 = this.headerTransformer;
        TextContentWidget$ContentBlock header_ = t.getHeader_();
        if (header_ == null) {
            header_ = new TextContentWidget$ContentBlock(null, null, null, null, 15, null);
        }
        NBAHeaderData nBAHeaderData = (NBAHeaderData) cVar3.transform(header_);
        c cVar4 = this.textInfoTransformer;
        TextInfo title = t.getTitle();
        if (title == null) {
            title = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2 = (TextInfoV2) cVar4.transform(title);
        c cVar5 = this.textInfoTransformer;
        TextInfo sub_title = t.getSub_title();
        if (sub_title == null) {
            sub_title = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV3 = (TextInfoV2) cVar5.transform(sub_title);
        c cVar6 = this.ctaTransformer;
        Cta cta = t.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar6.transform(cta);
        c cVar7 = this.liteMediaTransformer;
        LiteMedia media = t.getMedia();
        if (media == null) {
            media = new LiteMedia(null, null, null, null, 15, null);
        }
        return new NBAWidgetV2ItemData(nBAHeaderData, textInfoV2, textInfoV3, cta2, (NBALiteMediaData) cVar7.transform(media), r10);
    }
}
