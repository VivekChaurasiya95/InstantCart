package in.swiggy.android.compose.instamart.giftcard.orders.viewmodel;

import androidx.compose.foundation.lazy.staggeredgrid.t;
import androidx.work.impl.model.p;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.CardInfo;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.FailureResponse;
import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.gandalf.widgets.v2.Label;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.Padding;
import com.swiggy.gandalf.widgets.v2.PageOffset;
import com.swiggy.gandalf.widgets.v2.SuccessResponse;
import com.swiggy.im.v1.InfoDetail;
import com.swiggy.im.v1.InfoDetailAction;
import com.swiggy.im.v1.InfoDetailCard;
import com.swiggy.instamartgateway.discovery.v1.EvaluatePageResponse;
import in.swiggy.android.compose.instamart.giftcard.orders.data.GetGiftCardOrdersUseCase$NoOrdersException;
import in.swiggy.android.compose.instamart.giftcard.orders.data.i;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.commons.error.r;
import in.swiggy.android.tejas.commons.error.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.GiftCardOrdersViewModel$fetch$1", f = "GiftCardOrdersViewModel.kt", l = {ModuleDescriptor.MODULE_VERSION}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GiftCardOrdersViewModel$fetch$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33458a;
    public final /* synthetic */ h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f33459c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftCardOrdersViewModel$fetch$1(h hVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = hVar;
        this.f33459c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GiftCardOrdersViewModel$fetch$1(this.b, this.f33459c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GiftCardOrdersViewModel$fetch$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:176:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:253:0x0405  */
    /* JADX WARN: Code duplicated, block: B:255:0x040b  */
    /* JADX WARN: Code duplicated, block: B:257:0x0411  */
    /* JADX WARN: Code duplicated, block: B:259:0x041d  */
    /* JADX WARN: Code duplicated, block: B:261:0x042b  */
    /* JADX WARN: Code duplicated, block: B:263:0x0433  */
    /* JADX WARN: Code duplicated, block: B:264:0x0438  */
    /* JADX WARN: Code duplicated, block: B:266:0x043c  */
    /* JADX WARN: Code duplicated, block: B:267:0x043f  */
    /* JADX WARN: Code duplicated, block: B:270:0x0462  */
    /* JADX WARN: Code duplicated, block: B:272:0x0468  */
    /* JADX WARN: Code duplicated, block: B:273:0x046b  */
    /* JADX WARN: Code duplicated, block: B:275:0x046f  */
    /* JADX WARN: Code duplicated, block: B:276:0x0472  */
    /* JADX WARN: Code duplicated, block: B:321:0x02ae A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v13, types: [java.lang.Integer, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v20, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r15v32 */
    /* JADX WARN: Type inference failed for: r15v33 */
    /* JADX WARN: Type inference failed for: r15v34, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v35 */
    /* JADX WARN: Type inference failed for: r15v41 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v1, types: [in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData] */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r31v0 */
    /* JADX WARN: Type inference failed for: r31v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r31v2 */
    /* JADX WARN: Type inference failed for: r31v4 */
    /* JADX WARN: Type inference failed for: r31v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r31v6 */
    /* JADX WARN: Type inference failed for: r32v2 */
    /* JADX WARN: Type inference failed for: r32v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r32v4 */
    /* JADX WARN: Type inference failed for: r33v2 */
    /* JADX WARN: Type inference failed for: r33v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r33v4 */
    /* JADX WARN: Type inference failed for: r34v2 */
    /* JADX WARN: Type inference failed for: r34v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r34v4 */
    /* JADX WARN: Type inference failed for: r35v2 */
    /* JADX WARN: Type inference failed for: r35v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r35v4 */
    /* JADX WARN: Type inference failed for: r36v2 */
    /* JADX WARN: Type inference failed for: r36v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r36v4 */
    /* JADX WARN: Type inference failed for: r40v1 */
    /* JADX WARN: Type inference failed for: r40v2 */
    /* JADX WARN: Type inference failed for: r40v3 */
    /* JADX WARN: Type inference failed for: r40v4 */
    /* JADX WARN: Type inference failed for: r40v5 */
    /* JADX WARN: Type inference failed for: r40v6 */
    /* JADX WARN: Type inference failed for: r40v7 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v20, types: [in.swiggy.android.compose.instamart.error.b] */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r4v50, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r4v62, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v64 */
    /* JADX WARN: Type inference failed for: r4v65 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r7v18, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v23 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objB;
        Object value;
        Object objA;
        ?? title;
        Object aVar;
        ?? r4;
        PaginationState paginationState;
        FailureResponse failure;
        FailureResponse failure2;
        Object error_message;
        ?? r31;
        s qVar;
        String error_message2;
        ?? r40;
        Header header;
        Map<String, SuccessResponse.PageConfigs> configs;
        SuccessResponse.PageConfigs pageConfigs;
        PageOffset page_offset;
        String next_offset;
        boolean z;
        Throwable th;
        Object cVar;
        AnyMessage card;
        Layout.ContainerStyle container_style;
        Padding container_padding;
        Layout.ContainerStyle container_style2;
        Padding container_padding2;
        Layout.ContainerStyle container_style3;
        Padding container_padding3;
        Layout.ContainerStyle container_style4;
        Padding container_padding4;
        Cta.CtaMeta meta_info;
        Cta.CtaMeta meta_info2;
        Cta cta;
        Cta cta2;
        h hVar = this.b;
        Lazy lazy = hVar.o;
        q0 q0Var = hVar.f33479l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f33458a;
        boolean z2 = true;
        Throwable th2 = null;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.compose.instamart.giftcard.orders.data.b bVar = hVar.f33472e;
            in.swiggy.android.compose.instamart.giftcard.orders.data.a aVar2 = new in.swiggy.android.compose.instamart.giftcard.orders.data.a(hVar.f33471d.f33928a, this.f33459c);
            this.f33458a = 1;
            objB = bVar.b(aVar2, this);
            if (objB == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
            objB = obj;
        }
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) objB;
        boolean z3 = fVar instanceof in.swiggy.android.tejas.h;
        c cVar2 = c.f33467a;
        b bVar2 = b.f33466a;
        if (z3) {
            EvaluatePageResponse evaluatePageResponse = (EvaluatePageResponse) ((in.swiggy.android.tejas.h) fVar).c();
            in.swiggy.android.compose.instamart.giftcard.orders.data.d dVar = hVar.f33473f;
            dVar.getClass();
            evaluatePageResponse.getClass();
            SuccessResponse success = evaluatePageResponse.getSuccess();
            List<CardInfo> cards = success != null ? success.getCards() : null;
            if (cards == null) {
                cards = EmptyList.f87280a;
            }
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            for (Object obj2 : cards) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    Throwable th3 = th2;
                    a0.p();
                    throw th3;
                }
                Card card2 = ((CardInfo) obj2).getCard();
                if (card2 == null || (card = card2.getCard()) == null) {
                    z = z2;
                } else {
                    z = z2;
                    InfoDetailCard infoDetailCard = (InfoDetailCard) card.unpackOrNull(InfoDetailCard.ADAPTER);
                    if (infoDetailCard != null) {
                        Header header_ = infoDetailCard.getHeader_();
                        Object title2 = header_ != null ? header_.getTitle() : th2;
                        ?? r19 = title2 == null ? "" : title2;
                        Header header_2 = infoDetailCard.getHeader_();
                        Object subtitle = header_2 != null ? header_2.getSubtitle() : th2;
                        ?? r20 = subtitle == null ? "" : subtitle;
                        Header header_3 = infoDetailCard.getHeader_();
                        Object image_id = header_3 != null ? header_3.getImage_id() : th2;
                        ?? r21 = image_id == null ? "" : image_id;
                        List<InfoDetail> details = infoDetailCard.getDetails();
                        th = th2;
                        lazy = lazy;
                        ArrayList arrayList2 = new ArrayList(b0.q(details, 10));
                        Iterator it = details.iterator();
                        while (it.hasNext()) {
                            InfoDetail infoDetail = (InfoDetail) it.next();
                            Label label = infoDetail.getLabel();
                            Object text = label != null ? label.getText() : th;
                            Iterator it2 = it;
                            ?? r2 = text == null ? "" : text;
                            Label value_ = infoDetail.getValue_();
                            Object text2 = value_ != null ? value_.getText() : th;
                            EvaluatePageResponse evaluatePageResponse2 = evaluatePageResponse;
                            ?? r5 = text2 == null ? "" : text2;
                            Label value_2 = infoDetail.getValue_();
                            Object link = (value_2 == null || (cta2 = value_2.getCta()) == null) ? th : cta2.getLink();
                            InfoDetailCard infoDetailCard2 = infoDetailCard;
                            ?? r6 = link == null ? "" : link;
                            Label value_3 = infoDetail.getValue_();
                            ?? type = (value_3 == null || (cta = value_3.getCta()) == null) ? th : cta.getType();
                            if (type == 0) {
                                type = "";
                            }
                            arrayList2.add(new in.swiggy.android.compose.instamart.giftcard.orders.data.h(r2, r5, r6, type));
                            it = it2;
                            infoDetailCard = infoDetailCard2;
                            evaluatePageResponse = evaluatePageResponse2;
                        }
                        evaluatePageResponse = evaluatePageResponse;
                        InfoDetailCard infoDetailCard3 = infoDetailCard;
                        List<InfoDetailAction> actions = infoDetailCard3.getActions();
                        ArrayList arrayList3 = new ArrayList(b0.q(actions, 10));
                        Iterator it3 = actions.iterator();
                        while (it3.hasNext()) {
                            Cta cta3 = ((InfoDetailAction) it3.next()).getCta();
                            Object text3 = cta3 != null ? cta3.getText() : th;
                            ?? r32 = text3 == null ? "" : text3;
                            Object type2 = cta3 != null ? cta3.getType() : th;
                            ?? r33 = type2 == null ? "" : type2;
                            Object link2 = cta3 != null ? cta3.getLink() : th;
                            ?? r34 = link2 == null ? "" : link2;
                            Object dls_type = cta3 != null ? cta3.getDls_type() : th;
                            ?? r35 = dls_type == null ? "" : dls_type;
                            Object share_text = (cta3 == null || (meta_info2 = cta3.getMeta_info()) == null) ? th : meta_info2.getShare_text();
                            ?? r36 = share_text == null ? "" : share_text;
                            Object share_image = (cta3 == null || (meta_info = cta3.getMeta_info()) == null) ? th : meta_info.getShare_image();
                            arrayList3.add(new in.swiggy.android.compose.instamart.giftcard.orders.data.g(r32, r33, r34, r35, r36, share_image == null ? "" : share_image));
                        }
                        Layout layout = infoDetailCard3.getLayout();
                        int top = (layout == null || (container_style4 = layout.getContainer_style()) == null || (container_padding4 = container_style4.getContainer_padding()) == null) ? 0 : (int) container_padding4.getTop();
                        Layout layout2 = infoDetailCard3.getLayout();
                        int bottom = (layout2 == null || (container_style3 = layout2.getContainer_style()) == null || (container_padding3 = container_style3.getContainer_padding()) == null) ? 0 : (int) container_padding3.getBottom();
                        Layout layout3 = infoDetailCard3.getLayout();
                        int left = (layout3 == null || (container_style2 = layout3.getContainer_style()) == null || (container_padding2 = container_style2.getContainer_padding()) == null) ? 0 : (int) container_padding2.getLeft();
                        Layout layout4 = infoDetailCard3.getLayout();
                        i iVar = new i(top, bottom, left, (layout4 == null || (container_style = layout4.getContainer_style()) == null || (container_padding = container_style.getContainer_padding()) == null) ? 0 : (int) container_padding.getRight());
                        Analytics analytics_info = infoDetailCard3.getAnalytics_info();
                        cVar = new in.swiggy.android.compose.instamart.giftcard.orders.data.c(r19, r20, r21, arrayList2, arrayList3, iVar, analytics_info != null ? dVar.f33389a.transform(analytics_info) : th, i4);
                    }
                    if (cVar != null) {
                        arrayList.add(cVar);
                    }
                    z2 = z;
                    i3 = i4;
                    th2 = th;
                    lazy = lazy;
                    evaluatePageResponse = evaluatePageResponse;
                }
                th = th2;
                cVar = th;
                if (cVar != null) {
                    arrayList.add(cVar);
                }
                z2 = z;
                i3 = i4;
                th2 = th;
                lazy = lazy;
                evaluatePageResponse = evaluatePageResponse;
            }
            Lazy lazy2 = lazy;
            EvaluatePageResponse evaluatePageResponse3 = evaluatePageResponse;
            boolean z4 = z2;
            Throwable th4 = th2;
            ?? r3 = (success == null || (page_offset = success.getPage_offset()) == null || (next_offset = page_offset.getNext_offset()) == null || StringsKt.T(next_offset)) ? th4 : next_offset;
            Object config_info = (success == null || (configs = success.getConfigs()) == null || (pageConfigs = configs.get("HEADER")) == null) ? th4 : pageConfigs.getConfig_info();
            if (config_info == null) {
                title = th4;
                break;
            }
            Iterator it4 = ((Iterable) config_info).iterator();
            do {
                if (!it4.hasNext()) {
                    title = th4;
                    break;
                }
                AnyMessage card3 = ((Card) it4.next()).getCard();
                if (card3 == null || (header = (Header) card3.unpackOrNull(Header.ADAPTER)) == null || (title = header.getTitle()) == 0 || StringsKt.T(title)) {
                    title = th4;
                }
            } while (title == 0);
            boolean z5 = q0Var.getValue() instanceof a;
            ?? r7 = title;
            while (true) {
                Object value2 = q0Var.getValue();
                e eVar = (e) value2;
                if (eVar instanceof a) {
                    a aVar3 = (a) eVar;
                    ArrayList arrayList4 = aVar3.b;
                    int size = arrayList4.size();
                    ?? r41 = r7;
                    ArrayList arrayList5 = new ArrayList(b0.q(arrayList, 10));
                    Iterator it5 = arrayList.iterator();
                    int i5 = 0;
                    while (it5.hasNext()) {
                        Object next = it5.next();
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            a0.p();
                            throw th4;
                        }
                        in.swiggy.android.compose.instamart.giftcard.orders.data.c cVar3 = (in.swiggy.android.compose.instamart.giftcard.orders.data.c) next;
                        arrayList5.add(new in.swiggy.android.compose.instamart.giftcard.orders.data.c(cVar3.f33382a, cVar3.b, cVar3.f33383c, cVar3.f33384d, cVar3.f33385e, cVar3.f33386f, cVar3.f33387g, size + i5 + 1));
                        it5 = it5;
                        i5 = i6;
                    }
                    ArrayList arrayListJ0 = CollectionsKt.j0(arrayList5, arrayList4);
                    boolean z6 = (r3 == 0 || arrayList.isEmpty()) ? z4 : false;
                    hVar.p = z6 ? th4 : r3;
                    String str = aVar3.f33464a;
                    boolean zT = StringsKt.T(str);
                    ?? r8 = str;
                    if (zT) {
                        r8 = r41 == 0 ? "" : r41;
                    }
                    PaginationState paginationState2 = z6 ? PaginationState.Exhausted : PaginationState.Idle;
                    paginationState2.getClass();
                    aVar = new a(r8, arrayListJ0, paginationState2);
                    r40 = r41;
                } else {
                    ?? r42 = r7;
                    if (arrayList.isEmpty()) {
                        List list = in.swiggy.android.compose.instamart.giftcard.orders.data.b.f33380c;
                        FailureResponse failure3 = evaluatePageResponse3.getFailure();
                        if (CollectionsKt.N(list, failure3 != null ? Integer.valueOf(failure3.getError_code()) : th4)) {
                            aVar = bVar2;
                            r40 = r42;
                        } else if (arrayList.isEmpty()) {
                            failure = evaluatePageResponse3.getFailure();
                            if (failure != null) {
                                int error_code = failure.getError_code();
                                error_message2 = failure.getError_message();
                                if (error_message2 == null) {
                                    error_message2 = "";
                                }
                                qVar = new in.swiggy.android.tejas.commons.error.c(error_code, error_message2, evaluatePageResponse3.getTid(), evaluatePageResponse3.getSid());
                            } else {
                                failure2 = evaluatePageResponse3.getFailure();
                                if (failure2 != null) {
                                    error_message = failure2.getError_message();
                                } else {
                                    error_message = th4;
                                }
                                if (error_message == null) {
                                    r31 = "";
                                } else {
                                    r31 = error_message;
                                }
                                qVar = new q(r31, null, null, null, null, 30);
                            }
                            ?? r12 = th4;
                            ((in.swiggy.android.compose.instamart.error.b) lazy2.getF87262a()).a(qVar, new in.swiggy.android.logging.error.a("store-item-view-instamart", "mReferrer", r12), r12);
                            aVar = cVar2;
                            r40 = r42;
                        } else {
                            hVar.p = r3;
                            if (r42 == 0) {
                                r4 = "";
                            } else {
                                r4 = r42;
                            }
                            if (r3 == 0) {
                                paginationState = PaginationState.Exhausted;
                            } else {
                                paginationState = PaginationState.Idle;
                            }
                            aVar = new a(r4, arrayList, paginationState);
                            r40 = r42;
                        }
                    } else if (arrayList.isEmpty()) {
                        failure = evaluatePageResponse3.getFailure();
                        if (failure != null) {
                            int error_code2 = failure.getError_code();
                            error_message2 = failure.getError_message();
                            if (error_message2 == null) {
                                error_message2 = "";
                            }
                            qVar = new in.swiggy.android.tejas.commons.error.c(error_code2, error_message2, evaluatePageResponse3.getTid(), evaluatePageResponse3.getSid());
                        } else {
                            failure2 = evaluatePageResponse3.getFailure();
                            if (failure2 != null) {
                                error_message = failure2.getError_message();
                            } else {
                                error_message = th4;
                            }
                            if (error_message == null) {
                                r31 = "";
                            } else {
                                r31 = error_message;
                            }
                            qVar = new q(r31, null, null, null, null, 30);
                        }
                        ?? r13 = th4;
                        ((in.swiggy.android.compose.instamart.error.b) lazy2.getF87262a()).a(qVar, new in.swiggy.android.logging.error.a("store-item-view-instamart", "mReferrer", r13), r13);
                        aVar = cVar2;
                        r40 = r42;
                    } else {
                        hVar.p = r3;
                        if (r42 == 0) {
                            r4 = "";
                        } else {
                            r4 = r42;
                        }
                        if (r3 == 0) {
                            paginationState = PaginationState.Exhausted;
                        } else {
                            paginationState = PaginationState.Idle;
                        }
                        aVar = new a(r4, arrayList, paginationState);
                        r40 = r42;
                    }
                }
                if (q0Var.j(value2, aVar)) {
                    if (!z5 && !arrayList.isEmpty()) {
                        t tVar = hVar.f33474g;
                        tVar.getClass();
                        if (!arrayList.isEmpty()) {
                            in.swiggy.android.compose.instamart.giftcard.orders.data.c cVar4 = (in.swiggy.android.compose.instamart.giftcard.orders.data.c) CollectionsKt.U(arrayList);
                            if (!tVar.f4233a) {
                                tVar.f4233a = z4;
                                in.swiggy.android.analytics.interfaces.a aVar4 = (in.swiggy.android.analytics.interfaces.a) tVar.b;
                                aVar4.p(aVar4.s(t.m(cVar4), "screen-view", tVar.n(cVar4), 9999, tVar.d(cVar4), tVar.e(cVar4)));
                                break;
                            }
                            break;
                        }
                        break;
                    }
                    break;
                    break;
                }
                r7 = r40;
                th4 = null;
            }
        } else {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                p.j();
                return null;
            }
            in.swiggy.android.tejas.g gVar = (in.swiggy.android.tejas.g) fVar;
            if (q0Var.getValue() instanceof a) {
                do {
                    value = q0Var.getValue();
                    objA = (e) value;
                    a aVar5 = objA instanceof a ? (a) objA : null;
                    if (aVar5 != null) {
                        objA = a.a(aVar5, PaginationState.Idle);
                    }
                } while (!q0Var.j(value, objA));
            } else {
                s sVarA = gVar.a();
                r rVar = sVarA instanceof r ? (r) sVarA : null;
                if (rVar == null ? false : rVar.a() instanceof GetGiftCardOrdersUseCase$NoOrdersException) {
                    q0Var.l(null, bVar2);
                } else {
                    ((in.swiggy.android.compose.instamart.error.b) lazy.getF87262a()).a(gVar.a(), new in.swiggy.android.logging.error.a("store-item-view-instamart", "mReferrer", null), gVar.c());
                    q0Var.l(null, cVar2);
                }
            }
        }
        return Unit.f87273a;
    }
}
