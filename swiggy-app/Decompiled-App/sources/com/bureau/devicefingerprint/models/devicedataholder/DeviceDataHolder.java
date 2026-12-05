package com.bureau.devicefingerprint.models.devicedataholder;

import com.bureau.base.models.ApponomicsAppInfo;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.payu.threedsbase.constants.APIConstants;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0083\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0003\bÂ\u0001\b\u0016\u0018\u00002\u00020\u0001B£\u0005\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u000100\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u000102\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u000105\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u000107\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u000109\u0012\b\b\u0002\u0010:\u001a\u000205\u0012\b\b\u0002\u0010;\u001a\u00020<\u0012\b\b\u0002\u0010=\u001a\u000205\u0012\b\b\u0002\u0010>\u001a\u00020?\u0012\b\b\u0002\u0010@\u001a\u00020A\u0012\b\b\u0002\u0010B\u001a\u00020C\u0012\b\b\u0002\u0010D\u001a\u00020E\u0012\b\b\u0002\u0010F\u001a\u00020G\u0012\u0014\b\u0002\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030I\u0012\n\b\u0002\u0010J\u001a\u0004\u0018\u00010K\u0012\u000e\b\u0002\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00030M\u0012\b\b\u0002\u0010N\u001a\u00020O\u0012\u000e\b\u0002\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00030M\u0012\u0010\b\u0002\u0010Q\u001a\n\u0012\u0004\u0012\u00020R\u0018\u00010M\u0012\b\b\u0002\u0010S\u001a\u00020T\u0012\n\b\u0002\u0010U\u001a\u0004\u0018\u00010V\u0012\n\b\u0002\u0010W\u001a\u0004\u0018\u00010X\u0012\n\b\u0002\u0010Y\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010[\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\\\u001a\u0004\u0018\u000105\u0012\u0010\b\u0002\u0010]\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010M\u0012\n\b\u0002\u0010^\u001a\u0004\u0018\u000105¢\u0006\u0002\u0010_R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\u001c\u00103\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010a\"\u0004\bi\u0010cR\u001a\u0010@\u001a\u00020AX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\u001c\u0010J\u001a\u0004\u0018\u00010KX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\"\u0010Q\u001a\n\u0012\u0004\u0012\u00020R\u0018\u00010MX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R\u001e\u0010W\u001a\u0004\u0018\u00010XX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001e\u0010Y\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0082\u0001\u0010a\"\u0005\b\u0083\u0001\u0010cR\u001e\u0010>\u001a\u00020?X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R*\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030IX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001e\u0010F\u001a\u00020GX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001\"\u0006\b\u008e\u0001\u0010\u008f\u0001R \u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R \u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001R \u0010U\u001a\u0004\u0018\u00010VX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u0006\b\u009a\u0001\u0010\u009b\u0001R#\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u0015\n\u0003\u0010 \u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R \u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b¡\u0001\u0010¢\u0001\"\u0006\b£\u0001\u0010¤\u0001R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¥\u0001\u0010a\"\u0005\b¦\u0001\u0010cR\u001e\u0010N\u001a\u00020OX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b§\u0001\u0010¨\u0001\"\u0006\b©\u0001\u0010ª\u0001R \u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b«\u0001\u0010¬\u0001\"\u0006\b\u00ad\u0001\u0010®\u0001R#\u0010\\\u001a\u0004\u0018\u000105X\u0086\u000e¢\u0006\u0015\n\u0003\u0010³\u0001\u001a\u0006\b¯\u0001\u0010°\u0001\"\u0006\b±\u0001\u0010²\u0001R\u001e\u0010S\u001a\u00020TX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b´\u0001\u0010µ\u0001\"\u0006\b¶\u0001\u0010·\u0001R#\u0010^\u001a\u0004\u0018\u000105X\u0086\u000e¢\u0006\u0015\n\u0003\u0010³\u0001\u001a\u0006\b¸\u0001\u0010°\u0001\"\u0006\b¹\u0001\u0010²\u0001R\u001d\u0010=\u001a\u000205X\u0086\u000e¢\u0006\u0011\n\u0000\u001a\u0005\b=\u0010º\u0001\"\u0006\b»\u0001\u0010¼\u0001R\u001d\u0010:\u001a\u000205X\u0086\u000e¢\u0006\u0011\n\u0000\u001a\u0005\b:\u0010º\u0001\"\u0006\b¹\u0001\u0010¼\u0001R$\u0010]\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010MX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b½\u0001\u0010w\"\u0005\b¾\u0001\u0010yR\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¿\u0001\u0010a\"\u0005\bÀ\u0001\u0010cR \u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÁ\u0001\u0010Â\u0001\"\u0006\bÃ\u0001\u0010Ä\u0001R \u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÅ\u0001\u0010Æ\u0001\"\u0006\bÇ\u0001\u0010È\u0001R \u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÉ\u0001\u0010Ê\u0001\"\u0006\bË\u0001\u0010Ì\u0001R\u001e\u0010;\u001a\u00020<X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÍ\u0001\u0010Î\u0001\"\u0006\bÏ\u0001\u0010Ð\u0001R\u001e\u0010Z\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÑ\u0001\u0010a\"\u0005\bÒ\u0001\u0010cR \u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÓ\u0001\u0010Ô\u0001\"\u0006\bÕ\u0001\u0010Ö\u0001R \u0010\u001f\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b×\u0001\u0010Ø\u0001\"\u0006\bÙ\u0001\u0010Ú\u0001R \u0010!\u001a\u0004\u0018\u00010\"X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÛ\u0001\u0010Ü\u0001\"\u0006\bÝ\u0001\u0010Þ\u0001R \u0010#\u001a\u0004\u0018\u00010$X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bß\u0001\u0010à\u0001\"\u0006\bá\u0001\u0010â\u0001R\"\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00030MX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bã\u0001\u0010w\"\u0005\bä\u0001\u0010yR\u001e\u0010[\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bå\u0001\u0010a\"\u0005\bæ\u0001\u0010cR \u00108\u001a\u0004\u0018\u000109X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bç\u0001\u0010è\u0001\"\u0006\bé\u0001\u0010ê\u0001R#\u00104\u001a\u0004\u0018\u000105X\u0086\u000e¢\u0006\u0015\n\u0003\u0010³\u0001\u001a\u0006\bë\u0001\u0010°\u0001\"\u0006\bì\u0001\u0010²\u0001R\"\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00030MX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bí\u0001\u0010w\"\u0005\bî\u0001\u0010yR \u00106\u001a\u0004\u0018\u000107X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bï\u0001\u0010ð\u0001\"\u0006\bñ\u0001\u0010ò\u0001R\u001e\u0010%\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bó\u0001\u0010a\"\u0005\bô\u0001\u0010cR\u001e\u0010&\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bõ\u0001\u0010a\"\u0005\bö\u0001\u0010cR \u0010'\u001a\u0004\u0018\u00010(X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b÷\u0001\u0010ø\u0001\"\u0006\bù\u0001\u0010ú\u0001R \u0010)\u001a\u0004\u0018\u00010*X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bû\u0001\u0010ü\u0001\"\u0006\bý\u0001\u0010þ\u0001R \u0010+\u001a\u0004\u0018\u00010,X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÿ\u0001\u0010\u0080\u0002\"\u0006\b\u0081\u0002\u0010\u0082\u0002R\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0083\u0002\u0010a\"\u0005\b\u0084\u0002\u0010cR\u001e\u0010-\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0085\u0002\u0010a\"\u0005\b\u0086\u0002\u0010cR\u001e\u0010.\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0087\u0002\u0010a\"\u0005\b\u0088\u0002\u0010cR\u001e\u0010D\u001a\u00020EX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0089\u0002\u0010\u008a\u0002\"\u0006\b\u008b\u0002\u0010\u008c\u0002R#\u00101\u001a\u0004\u0018\u000102X\u0086\u000e¢\u0006\u0015\n\u0003\u0010\u0091\u0002\u001a\u0006\b\u008d\u0002\u0010\u008e\u0002\"\u0006\b\u008f\u0002\u0010\u0090\u0002R\u001e\u0010B\u001a\u00020CX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0092\u0002\u0010\u0093\u0002\"\u0006\b\u0094\u0002\u0010\u0095\u0002R \u0010/\u001a\u0004\u0018\u000100X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0096\u0002\u0010\u0097\u0002\"\u0006\b\u0098\u0002\u0010\u0099\u0002¨\u0006\u009a\u0002"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/DeviceDataHolder;", "", "advertisingID_", "", "androidId_", "Lcom/bureau/devicefingerprint/models/devicedataholder/AndroidId;", "batteryInfo_", "Lcom/bureau/devicefingerprint/models/devicedataholder/BatteryInfo;", "cpuInfo_", "Lcom/bureau/devicefingerprint/models/devicedataholder/CpuInfo;", "debuggerInfo_", "Lcom/bureau/devicefingerprint/models/devicedataholder/DebuggerInfo;", "elapsedTime_", "", "fingerPrintSensorInfo_", "Lcom/bureau/devicefingerprint/models/devicedataholder/FingerPrintSensorInfo;", "flow_", "gsfId_", "Lcom/bureau/devicefingerprint/models/devicedataholder/GsfId;", "appSetId", "Lcom/bureau/devicefingerprint/models/devicedataholder/AppSetId;", "keyStoreKey_", "locationInfo_", "Lcom/bureau/devicefingerprint/models/devicedataholder/LocationInfo;", "mediaDrmId_", "Lcom/bureau/devicefingerprint/models/devicedataholder/MediaDrmId;", "tsH", "memInfo_", "Lcom/bureau/devicefingerprint/models/devicedataholder/MemInfo;", "ndkInfo_", "Lcom/bureau/devicefingerprint/models/devicedataholder/NdkInfo;", "networkInfo_", "Lcom/bureau/devicefingerprint/models/devicedataholder/NetworkInfo;", "osBuildInfo_", "Lcom/bureau/devicefingerprint/models/devicedataholder/OsBuildInfo;", "packageManagerInfo_", "Lcom/bureau/devicefingerprint/models/devicedataholder/PackageManagerInfo;", "sdkVersion_", "sessionId_", "settingsInfo_", "Lcom/bureau/devicefingerprint/models/devicedataholder/SettingsInfo;", "signaturesInfo_", "Lcom/bureau/devicefingerprint/models/devicedataholder/SignaturesInfo;", "systemProperties_", "Lcom/bureau/devicefingerprint/models/devicedataholder/SystemProperties;", "uniqueFileId_", "userId_", "webInfo_", "Lcom/bureau/devicefingerprint/models/devicedataholder/WebInfo;", "voiceCallMode_", "", "appDirectorypath_", "remoteControlDetected", "", "screenInfo_", "Lcom/bureau/devicefingerprint/models/devicedataholder/ScreenInfoHolder;", "rawParameters", "Lcom/bureau/devicefingerprint/models/devicedataholder/RawParameters;", "isHookingDetected", APIConstants.PAYMENT_API_META_DATA, "Lcom/bureau/devicefingerprint/models/devicedataholder/MetaData;", "isEmulatorDetectedAdvanced", "cameraInjectionInfo", "Lcom/bureau/devicefingerprint/models/devicedataholder/CameraInjectionInfo;", "appGuidInfo", "Lcom/bureau/devicefingerprint/models/devicedataholder/AppGuidInfo;", "wallpaperInfo", "Lcom/bureau/devicefingerprint/models/devicedataholder/WallpaperInfo;", "virtualOSDetectionInfo", "Lcom/bureau/devicefingerprint/models/devicedataholder/VirtualOSDetectionInfo;", "cloningInfo", "Lcom/bureau/devicefingerprint/models/devicedataholder/CloningInfo;", "clientMetaInfo", "", "appInstallerSource", "Lcom/bureau/devicefingerprint/models/devicedataholder/InstallerSource;", "riskyAppsInstalled", "", "gpuInfo", "Lcom/bureau/devicefingerprint/models/devicedataholder/GPUInfo;", "permissionsGranted", "apponomicsData", "Lcom/bureau/base/models/ApponomicsAppInfo;", "hdi", "Lcom/bureau/devicefingerprint/models/devicedataholder/Hdi;", "ei", "Lcom/bureau/devicefingerprint/models/devicedataholder/Ei;", "bb", "Lcom/bureau/devicefingerprint/models/devicedataholder/BehavioralBiometricsData;", "cId", "nce", "pnh", "h1", "kbulb", "hookingDetected", "(Ljava/lang/String;Lcom/bureau/devicefingerprint/models/devicedataholder/AndroidId;Lcom/bureau/devicefingerprint/models/devicedataholder/BatteryInfo;Lcom/bureau/devicefingerprint/models/devicedataholder/CpuInfo;Lcom/bureau/devicefingerprint/models/devicedataholder/DebuggerInfo;Ljava/lang/Long;Lcom/bureau/devicefingerprint/models/devicedataholder/FingerPrintSensorInfo;Ljava/lang/String;Lcom/bureau/devicefingerprint/models/devicedataholder/GsfId;Lcom/bureau/devicefingerprint/models/devicedataholder/AppSetId;Ljava/lang/String;Lcom/bureau/devicefingerprint/models/devicedataholder/LocationInfo;Lcom/bureau/devicefingerprint/models/devicedataholder/MediaDrmId;Ljava/lang/String;Lcom/bureau/devicefingerprint/models/devicedataholder/MemInfo;Lcom/bureau/devicefingerprint/models/devicedataholder/NdkInfo;Lcom/bureau/devicefingerprint/models/devicedataholder/NetworkInfo;Lcom/bureau/devicefingerprint/models/devicedataholder/OsBuildInfo;Lcom/bureau/devicefingerprint/models/devicedataholder/PackageManagerInfo;Ljava/lang/String;Ljava/lang/String;Lcom/bureau/devicefingerprint/models/devicedataholder/SettingsInfo;Lcom/bureau/devicefingerprint/models/devicedataholder/SignaturesInfo;Lcom/bureau/devicefingerprint/models/devicedataholder/SystemProperties;Ljava/lang/String;Ljava/lang/String;Lcom/bureau/devicefingerprint/models/devicedataholder/WebInfo;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Lcom/bureau/devicefingerprint/models/devicedataholder/ScreenInfoHolder;Lcom/bureau/devicefingerprint/models/devicedataholder/RawParameters;ZLcom/bureau/devicefingerprint/models/devicedataholder/MetaData;ZLcom/bureau/devicefingerprint/models/devicedataholder/CameraInjectionInfo;Lcom/bureau/devicefingerprint/models/devicedataholder/AppGuidInfo;Lcom/bureau/devicefingerprint/models/devicedataholder/WallpaperInfo;Lcom/bureau/devicefingerprint/models/devicedataholder/VirtualOSDetectionInfo;Lcom/bureau/devicefingerprint/models/devicedataholder/CloningInfo;Ljava/util/Map;Lcom/bureau/devicefingerprint/models/devicedataholder/InstallerSource;Ljava/util/List;Lcom/bureau/devicefingerprint/models/devicedataholder/GPUInfo;Ljava/util/List;Ljava/util/List;Lcom/bureau/devicefingerprint/models/devicedataholder/Hdi;Lcom/bureau/devicefingerprint/models/devicedataholder/Ei;Lcom/bureau/devicefingerprint/models/devicedataholder/BehavioralBiometricsData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;)V", "getAdvertisingID_", "()Ljava/lang/String;", "setAdvertisingID_", "(Ljava/lang/String;)V", "getAndroidId_", "()Lcom/bureau/devicefingerprint/models/devicedataholder/AndroidId;", "setAndroidId_", "(Lcom/bureau/devicefingerprint/models/devicedataholder/AndroidId;)V", "getAppDirectorypath_", "setAppDirectorypath_", "getAppGuidInfo", "()Lcom/bureau/devicefingerprint/models/devicedataholder/AppGuidInfo;", "setAppGuidInfo", "(Lcom/bureau/devicefingerprint/models/devicedataholder/AppGuidInfo;)V", "getAppInstallerSource", "()Lcom/bureau/devicefingerprint/models/devicedataholder/InstallerSource;", "setAppInstallerSource", "(Lcom/bureau/devicefingerprint/models/devicedataholder/InstallerSource;)V", "getAppSetId", "()Lcom/bureau/devicefingerprint/models/devicedataholder/AppSetId;", "setAppSetId", "(Lcom/bureau/devicefingerprint/models/devicedataholder/AppSetId;)V", "getApponomicsData", "()Ljava/util/List;", "setApponomicsData", "(Ljava/util/List;)V", "getBatteryInfo_", "()Lcom/bureau/devicefingerprint/models/devicedataholder/BatteryInfo;", "setBatteryInfo_", "(Lcom/bureau/devicefingerprint/models/devicedataholder/BatteryInfo;)V", "getBb", "()Lcom/bureau/devicefingerprint/models/devicedataholder/BehavioralBiometricsData;", "setBb", "(Lcom/bureau/devicefingerprint/models/devicedataholder/BehavioralBiometricsData;)V", "getCId", "setCId", "getCameraInjectionInfo", "()Lcom/bureau/devicefingerprint/models/devicedataholder/CameraInjectionInfo;", "setCameraInjectionInfo", "(Lcom/bureau/devicefingerprint/models/devicedataholder/CameraInjectionInfo;)V", "getClientMetaInfo", "()Ljava/util/Map;", "setClientMetaInfo", "(Ljava/util/Map;)V", "getCloningInfo", "()Lcom/bureau/devicefingerprint/models/devicedataholder/CloningInfo;", "setCloningInfo", "(Lcom/bureau/devicefingerprint/models/devicedataholder/CloningInfo;)V", "getCpuInfo_", "()Lcom/bureau/devicefingerprint/models/devicedataholder/CpuInfo;", "setCpuInfo_", "(Lcom/bureau/devicefingerprint/models/devicedataholder/CpuInfo;)V", "getDebuggerInfo_", "()Lcom/bureau/devicefingerprint/models/devicedataholder/DebuggerInfo;", "setDebuggerInfo_", "(Lcom/bureau/devicefingerprint/models/devicedataholder/DebuggerInfo;)V", "getEi", "()Lcom/bureau/devicefingerprint/models/devicedataholder/Ei;", "setEi", "(Lcom/bureau/devicefingerprint/models/devicedataholder/Ei;)V", "getElapsedTime_", "()Ljava/lang/Long;", "setElapsedTime_", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getFingerPrintSensorInfo_", "()Lcom/bureau/devicefingerprint/models/devicedataholder/FingerPrintSensorInfo;", "setFingerPrintSensorInfo_", "(Lcom/bureau/devicefingerprint/models/devicedataholder/FingerPrintSensorInfo;)V", "getFlow_", "setFlow_", "getGpuInfo", "()Lcom/bureau/devicefingerprint/models/devicedataholder/GPUInfo;", "setGpuInfo", "(Lcom/bureau/devicefingerprint/models/devicedataholder/GPUInfo;)V", "getGsfId_", "()Lcom/bureau/devicefingerprint/models/devicedataholder/GsfId;", "setGsfId_", "(Lcom/bureau/devicefingerprint/models/devicedataholder/GsfId;)V", "getH1", "()Ljava/lang/Boolean;", "setH1", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getHdi", "()Lcom/bureau/devicefingerprint/models/devicedataholder/Hdi;", "setHdi", "(Lcom/bureau/devicefingerprint/models/devicedataholder/Hdi;)V", "getHookingDetected", "setHookingDetected", "()Z", "setEmulatorDetectedAdvanced", "(Z)V", "getKbulb", "setKbulb", "getKeyStoreKey_", "setKeyStoreKey_", "getLocationInfo_", "()Lcom/bureau/devicefingerprint/models/devicedataholder/LocationInfo;", "setLocationInfo_", "(Lcom/bureau/devicefingerprint/models/devicedataholder/LocationInfo;)V", "getMediaDrmId_", "()Lcom/bureau/devicefingerprint/models/devicedataholder/MediaDrmId;", "setMediaDrmId_", "(Lcom/bureau/devicefingerprint/models/devicedataholder/MediaDrmId;)V", "getMemInfo_", "()Lcom/bureau/devicefingerprint/models/devicedataholder/MemInfo;", "setMemInfo_", "(Lcom/bureau/devicefingerprint/models/devicedataholder/MemInfo;)V", "getMetaData", "()Lcom/bureau/devicefingerprint/models/devicedataholder/MetaData;", "setMetaData", "(Lcom/bureau/devicefingerprint/models/devicedataholder/MetaData;)V", "getNce", "setNce", "getNdkInfo_", "()Lcom/bureau/devicefingerprint/models/devicedataholder/NdkInfo;", "setNdkInfo_", "(Lcom/bureau/devicefingerprint/models/devicedataholder/NdkInfo;)V", "getNetworkInfo_", "()Lcom/bureau/devicefingerprint/models/devicedataholder/NetworkInfo;", "setNetworkInfo_", "(Lcom/bureau/devicefingerprint/models/devicedataholder/NetworkInfo;)V", "getOsBuildInfo_", "()Lcom/bureau/devicefingerprint/models/devicedataholder/OsBuildInfo;", "setOsBuildInfo_", "(Lcom/bureau/devicefingerprint/models/devicedataholder/OsBuildInfo;)V", "getPackageManagerInfo_", "()Lcom/bureau/devicefingerprint/models/devicedataholder/PackageManagerInfo;", "setPackageManagerInfo_", "(Lcom/bureau/devicefingerprint/models/devicedataholder/PackageManagerInfo;)V", "getPermissionsGranted", "setPermissionsGranted", "getPnh", "setPnh", "getRawParameters", "()Lcom/bureau/devicefingerprint/models/devicedataholder/RawParameters;", "setRawParameters", "(Lcom/bureau/devicefingerprint/models/devicedataholder/RawParameters;)V", "getRemoteControlDetected", "setRemoteControlDetected", "getRiskyAppsInstalled", "setRiskyAppsInstalled", "getScreenInfo_", "()Lcom/bureau/devicefingerprint/models/devicedataholder/ScreenInfoHolder;", "setScreenInfo_", "(Lcom/bureau/devicefingerprint/models/devicedataholder/ScreenInfoHolder;)V", "getSdkVersion_", "setSdkVersion_", "getSessionId_", "setSessionId_", "getSettingsInfo_", "()Lcom/bureau/devicefingerprint/models/devicedataholder/SettingsInfo;", "setSettingsInfo_", "(Lcom/bureau/devicefingerprint/models/devicedataholder/SettingsInfo;)V", "getSignaturesInfo_", "()Lcom/bureau/devicefingerprint/models/devicedataholder/SignaturesInfo;", "setSignaturesInfo_", "(Lcom/bureau/devicefingerprint/models/devicedataholder/SignaturesInfo;)V", "getSystemProperties_", "()Lcom/bureau/devicefingerprint/models/devicedataholder/SystemProperties;", "setSystemProperties_", "(Lcom/bureau/devicefingerprint/models/devicedataholder/SystemProperties;)V", "getTsH", "setTsH", "getUniqueFileId_", "setUniqueFileId_", "getUserId_", "setUserId_", "getVirtualOSDetectionInfo", "()Lcom/bureau/devicefingerprint/models/devicedataholder/VirtualOSDetectionInfo;", "setVirtualOSDetectionInfo", "(Lcom/bureau/devicefingerprint/models/devicedataholder/VirtualOSDetectionInfo;)V", "getVoiceCallMode_", "()Ljava/lang/Integer;", "setVoiceCallMode_", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getWallpaperInfo", "()Lcom/bureau/devicefingerprint/models/devicedataholder/WallpaperInfo;", "setWallpaperInfo", "(Lcom/bureau/devicefingerprint/models/devicedataholder/WallpaperInfo;)V", "getWebInfo_", "()Lcom/bureau/devicefingerprint/models/devicedataholder/WebInfo;", "setWebInfo_", "(Lcom/bureau/devicefingerprint/models/devicedataholder/WebInfo;)V", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class DeviceDataHolder {
    private String advertisingID_;
    private AndroidId androidId_;
    private String appDirectorypath_;

    @NotNull
    private AppGuidInfo appGuidInfo;
    private InstallerSource appInstallerSource;
    private AppSetId appSetId;
    private List<ApponomicsAppInfo> apponomicsData;
    private BatteryInfo batteryInfo_;
    private BehavioralBiometricsData bb;
    private String cId;

    @NotNull
    private CameraInjectionInfo cameraInjectionInfo;

    @NotNull
    private Map<String, String> clientMetaInfo;

    @NotNull
    private CloningInfo cloningInfo;
    private CpuInfo cpuInfo_;
    private DebuggerInfo debuggerInfo_;
    private Ei ei;
    private Long elapsedTime_;
    private FingerPrintSensorInfo fingerPrintSensorInfo_;
    private String flow_;

    @NotNull
    private GPUInfo gpuInfo;
    private GsfId gsfId_;
    private Boolean h1;

    @NotNull
    private Hdi hdi;
    private Boolean hookingDetected;
    private boolean isEmulatorDetectedAdvanced;
    private boolean isHookingDetected;
    private List<String> kbulb;
    private String keyStoreKey_;
    private LocationInfo locationInfo_;
    private MediaDrmId mediaDrmId_;
    private MemInfo memInfo_;

    @NotNull
    private MetaData metaData;
    private String nce;
    private NdkInfo ndkInfo_;
    private NetworkInfo networkInfo_;
    private OsBuildInfo osBuildInfo_;
    private PackageManagerInfo packageManagerInfo_;

    @NotNull
    private List<String> permissionsGranted;
    private String pnh;
    private RawParameters rawParameters;
    private Boolean remoteControlDetected;

    @NotNull
    private List<String> riskyAppsInstalled;
    private ScreenInfoHolder screenInfo_;
    private String sdkVersion_;
    private String sessionId_;
    private SettingsInfo settingsInfo_;
    private SignaturesInfo signaturesInfo_;
    private SystemProperties systemProperties_;
    private String tsH;
    private String uniqueFileId_;
    private String userId_;

    @NotNull
    private VirtualOSDetectionInfo virtualOSDetectionInfo;
    private Integer voiceCallMode_;

    @NotNull
    private WallpaperInfo wallpaperInfo;
    private WebInfo webInfo_;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r100v1, types: [com.bureau.devicefingerprint.models.devicedataholder.BehavioralBiometricsData] */
    /* JADX WARN: Type inference failed for: r101v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r102v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r103v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r104v1, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r105v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r106v1 */
    /* JADX WARN: Type inference failed for: r106v2, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r106v3 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.String, kotlin.jvm.internal.DefaultConstructorMarker] */
    public DeviceDataHolder(String str, AndroidId androidId, BatteryInfo batteryInfo, CpuInfo cpuInfo, DebuggerInfo debuggerInfo, Long l2, FingerPrintSensorInfo fingerPrintSensorInfo, String str2, GsfId gsfId, AppSetId appSetId, String str3, LocationInfo locationInfo, MediaDrmId mediaDrmId, String str4, MemInfo memInfo, NdkInfo ndkInfo, NetworkInfo networkInfo, OsBuildInfo osBuildInfo, PackageManagerInfo packageManagerInfo, String str5, String str6, SettingsInfo settingsInfo, SignaturesInfo signaturesInfo, SystemProperties systemProperties, String str7, String str8, WebInfo webInfo, Integer num, String str9, Boolean bool, ScreenInfoHolder screenInfoHolder, RawParameters rawParameters, boolean z, MetaData metaData, boolean z2, CameraInjectionInfo cameraInjectionInfo, AppGuidInfo appGuidInfo, WallpaperInfo wallpaperInfo, VirtualOSDetectionInfo virtualOSDetectionInfo, CloningInfo cloningInfo, Map map, InstallerSource installerSource, List list, GPUInfo gPUInfo, List list2, List list3, Hdi hdi, Ei ei, BehavioralBiometricsData behavioralBiometricsData, String str10, String str11, String str12, Boolean bool2, List list4, Boolean bool3, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z3;
        ?? r4;
        CameraInjectionInfo cameraInjectionInfo2;
        Ei ei2;
        Hdi hdi2;
        String str13 = (i2 & 1) != 0 ? null : str;
        AndroidId androidId2 = (i2 & 2) != 0 ? null : androidId;
        BatteryInfo batteryInfo2 = (i2 & 4) != 0 ? null : batteryInfo;
        CpuInfo cpuInfo2 = (i2 & 8) != 0 ? null : cpuInfo;
        DebuggerInfo debuggerInfo2 = (i2 & 16) != 0 ? null : debuggerInfo;
        Long l3 = (i2 & 32) != 0 ? null : l2;
        FingerPrintSensorInfo fingerPrintSensorInfo2 = (i2 & 64) != 0 ? null : fingerPrintSensorInfo;
        String str14 = (i2 & 128) != 0 ? null : str2;
        GsfId gsfId2 = (i2 & 256) != 0 ? null : gsfId;
        AppSetId appSetId2 = (i2 & 512) != 0 ? null : appSetId;
        String str15 = (i2 & 1024) != 0 ? null : str3;
        LocationInfo locationInfo2 = (i2 & Barcode.FORMAT_PDF417) != 0 ? null : locationInfo;
        MediaDrmId mediaDrmId2 = (i2 & 4096) != 0 ? null : mediaDrmId;
        String str16 = (i2 & 8192) != 0 ? null : str4;
        String str17 = str13;
        MemInfo memInfo2 = (i2 & 16384) != 0 ? null : memInfo;
        NdkInfo ndkInfo2 = (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : ndkInfo;
        NetworkInfo networkInfo2 = (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : networkInfo;
        OsBuildInfo osBuildInfo2 = (i2 & 131072) != 0 ? null : osBuildInfo;
        PackageManagerInfo packageManagerInfo2 = (i2 & 262144) != 0 ? null : packageManagerInfo;
        String str18 = (i2 & 524288) != 0 ? null : str5;
        String str19 = (i2 & 1048576) != 0 ? null : str6;
        SettingsInfo settingsInfo2 = (i2 & 2097152) != 0 ? null : settingsInfo;
        SignaturesInfo signaturesInfo2 = (i2 & 4194304) != 0 ? null : signaturesInfo;
        SystemProperties systemProperties2 = (i2 & 8388608) != 0 ? null : systemProperties;
        String str20 = (i2 & 16777216) != 0 ? null : str7;
        String str21 = (i2 & 33554432) != 0 ? null : str8;
        WebInfo webInfo2 = (i2 & 67108864) != 0 ? null : webInfo;
        Integer num2 = (i2 & 134217728) != 0 ? null : num;
        String str22 = (i2 & 268435456) != 0 ? null : str9;
        Boolean bool4 = (i2 & 536870912) != 0 ? null : bool;
        ScreenInfoHolder screenInfoHolder2 = (i2 & 1073741824) != 0 ? null : screenInfoHolder;
        RawParameters rawParameters2 = (i2 & Integer.MIN_VALUE) != 0 ? null : rawParameters;
        boolean z4 = (i3 & 1) != 0 ? false : z;
        MetaData metaData2 = (i3 & 2) != 0 ? new MetaData(false, false, null, 7, null) : metaData;
        boolean z5 = (i3 & 4) != 0 ? false : z2;
        MemInfo memInfo3 = memInfo2;
        if ((i3 & 8) != 0) {
            z3 = false;
            r4 = 0;
            cameraInjectionInfo2 = new CameraInjectionInfo(false, null, 3, null);
        } else {
            z3 = false;
            r4 = 0;
            cameraInjectionInfo2 = cameraInjectionInfo;
        }
        CameraInjectionInfo cameraInjectionInfo3 = cameraInjectionInfo2;
        AppGuidInfo appGuidInfo2 = (i3 & 16) != 0 ? new AppGuidInfo(r4, z3, 3, r4) : appGuidInfo;
        WallpaperInfo wallpaperInfo2 = (i3 & 32) != 0 ? new WallpaperInfo(null, false, null, null, null, 31, null) : wallpaperInfo;
        VirtualOSDetectionInfo virtualOSDetectionInfo2 = (i3 & 64) != 0 ? new VirtualOSDetectionInfo(false, false, false, 7, null) : virtualOSDetectionInfo;
        CloningInfo cloningInfo2 = (i3 & 128) != 0 ? new CloningInfo(false, false, false, 7, null) : cloningInfo;
        Map mapC = (i3 & 256) != 0 ? p0.c() : map;
        InstallerSource installerSource2 = (i3 & 512) != 0 ? null : installerSource;
        List list5 = (i3 & 1024) != 0 ? EmptyList.f87280a : list;
        GPUInfo gPUInfo2 = (i3 & Barcode.FORMAT_PDF417) != 0 ? new GPUInfo(null, null, null, null, 15, null) : gPUInfo;
        List list6 = (i3 & 4096) != 0 ? EmptyList.f87280a : list2;
        List list7 = (i3 & 8192) != 0 ? null : list3;
        if ((i3 & 16384) != 0) {
            ei2 = null;
            hdi2 = new Hdi(null, null, 3, null);
        } else {
            ei2 = null;
            hdi2 = hdi;
        }
        this(str17, androidId2, batteryInfo2, cpuInfo2, debuggerInfo2, l3, fingerPrintSensorInfo2, str14, gsfId2, appSetId2, str15, locationInfo2, mediaDrmId2, str16, memInfo3, ndkInfo2, networkInfo2, osBuildInfo2, packageManagerInfo2, str18, str19, settingsInfo2, signaturesInfo2, systemProperties2, str20, str21, webInfo2, num2, str22, bool4, screenInfoHolder2, rawParameters2, z4, metaData2, z5, cameraInjectionInfo3, appGuidInfo2, wallpaperInfo2, virtualOSDetectionInfo2, cloningInfo2, mapC, installerSource2, list5, gPUInfo2, list6, list7, hdi2, (i3 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? ei2 : ei, (i3 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? ei2 : behavioralBiometricsData, (i3 & 131072) != 0 ? ei2 : str10, (i3 & 262144) != 0 ? ei2 : str11, (i3 & 524288) != 0 ? ei2 : str12, (i3 & 1048576) != 0 ? ei2 : bool2, (i3 & 2097152) != 0 ? ei2 : list4, (i3 & 4194304) != 0 ? ei2 : bool3);
    }

    public final String getAdvertisingID_() {
        return this.advertisingID_;
    }

    public final AndroidId getAndroidId_() {
        return this.androidId_;
    }

    public final String getAppDirectorypath_() {
        return this.appDirectorypath_;
    }

    @NotNull
    public final AppGuidInfo getAppGuidInfo() {
        return this.appGuidInfo;
    }

    public final InstallerSource getAppInstallerSource() {
        return this.appInstallerSource;
    }

    public final AppSetId getAppSetId() {
        return this.appSetId;
    }

    public final List<ApponomicsAppInfo> getApponomicsData() {
        return this.apponomicsData;
    }

    public final BatteryInfo getBatteryInfo_() {
        return this.batteryInfo_;
    }

    public final BehavioralBiometricsData getBb() {
        return this.bb;
    }

    public final String getCId() {
        return this.cId;
    }

    @NotNull
    public final CameraInjectionInfo getCameraInjectionInfo() {
        return this.cameraInjectionInfo;
    }

    @NotNull
    public final Map<String, String> getClientMetaInfo() {
        return this.clientMetaInfo;
    }

    @NotNull
    public final CloningInfo getCloningInfo() {
        return this.cloningInfo;
    }

    public final CpuInfo getCpuInfo_() {
        return this.cpuInfo_;
    }

    public final DebuggerInfo getDebuggerInfo_() {
        return this.debuggerInfo_;
    }

    public final Ei getEi() {
        return this.ei;
    }

    public final Long getElapsedTime_() {
        return this.elapsedTime_;
    }

    public final FingerPrintSensorInfo getFingerPrintSensorInfo_() {
        return this.fingerPrintSensorInfo_;
    }

    public final String getFlow_() {
        return this.flow_;
    }

    @NotNull
    public final GPUInfo getGpuInfo() {
        return this.gpuInfo;
    }

    public final GsfId getGsfId_() {
        return this.gsfId_;
    }

    public final Boolean getH1() {
        return this.h1;
    }

    @NotNull
    public final Hdi getHdi() {
        return this.hdi;
    }

    public final Boolean getHookingDetected() {
        return this.hookingDetected;
    }

    public final List<String> getKbulb() {
        return this.kbulb;
    }

    public final String getKeyStoreKey_() {
        return this.keyStoreKey_;
    }

    public final LocationInfo getLocationInfo_() {
        return this.locationInfo_;
    }

    public final MediaDrmId getMediaDrmId_() {
        return this.mediaDrmId_;
    }

    public final MemInfo getMemInfo_() {
        return this.memInfo_;
    }

    @NotNull
    public final MetaData getMetaData() {
        return this.metaData;
    }

    public final String getNce() {
        return this.nce;
    }

    public final NdkInfo getNdkInfo_() {
        return this.ndkInfo_;
    }

    public final NetworkInfo getNetworkInfo_() {
        return this.networkInfo_;
    }

    public final OsBuildInfo getOsBuildInfo_() {
        return this.osBuildInfo_;
    }

    public final PackageManagerInfo getPackageManagerInfo_() {
        return this.packageManagerInfo_;
    }

    @NotNull
    public final List<String> getPermissionsGranted() {
        return this.permissionsGranted;
    }

    public final String getPnh() {
        return this.pnh;
    }

    public final RawParameters getRawParameters() {
        return this.rawParameters;
    }

    public final Boolean getRemoteControlDetected() {
        return this.remoteControlDetected;
    }

    @NotNull
    public final List<String> getRiskyAppsInstalled() {
        return this.riskyAppsInstalled;
    }

    public final ScreenInfoHolder getScreenInfo_() {
        return this.screenInfo_;
    }

    public final String getSdkVersion_() {
        return this.sdkVersion_;
    }

    public final String getSessionId_() {
        return this.sessionId_;
    }

    public final SettingsInfo getSettingsInfo_() {
        return this.settingsInfo_;
    }

    public final SignaturesInfo getSignaturesInfo_() {
        return this.signaturesInfo_;
    }

    public final SystemProperties getSystemProperties_() {
        return this.systemProperties_;
    }

    public final String getTsH() {
        return this.tsH;
    }

    public final String getUniqueFileId_() {
        return this.uniqueFileId_;
    }

    public final String getUserId_() {
        return this.userId_;
    }

    @NotNull
    public final VirtualOSDetectionInfo getVirtualOSDetectionInfo() {
        return this.virtualOSDetectionInfo;
    }

    public final Integer getVoiceCallMode_() {
        return this.voiceCallMode_;
    }

    @NotNull
    public final WallpaperInfo getWallpaperInfo() {
        return this.wallpaperInfo;
    }

    public final WebInfo getWebInfo_() {
        return this.webInfo_;
    }

    /* JADX INFO: renamed from: isEmulatorDetectedAdvanced, reason: from getter */
    public final boolean getIsEmulatorDetectedAdvanced() {
        return this.isEmulatorDetectedAdvanced;
    }

    /* JADX INFO: renamed from: isHookingDetected, reason: from getter */
    public final boolean getIsHookingDetected() {
        return this.isHookingDetected;
    }

    public final void setAdvertisingID_(String str) {
        this.advertisingID_ = str;
    }

    public final void setAndroidId_(AndroidId androidId) {
        this.androidId_ = androidId;
    }

    public final void setAppDirectorypath_(String str) {
        this.appDirectorypath_ = str;
    }

    public final void setAppGuidInfo(@NotNull AppGuidInfo appGuidInfo) {
        appGuidInfo.getClass();
        this.appGuidInfo = appGuidInfo;
    }

    public final void setAppInstallerSource(InstallerSource installerSource) {
        this.appInstallerSource = installerSource;
    }

    public final void setAppSetId(AppSetId appSetId) {
        this.appSetId = appSetId;
    }

    public final void setApponomicsData(List<ApponomicsAppInfo> list) {
        this.apponomicsData = list;
    }

    public final void setBatteryInfo_(BatteryInfo batteryInfo) {
        this.batteryInfo_ = batteryInfo;
    }

    public final void setBb(BehavioralBiometricsData behavioralBiometricsData) {
        this.bb = behavioralBiometricsData;
    }

    public final void setCId(String str) {
        this.cId = str;
    }

    public final void setCameraInjectionInfo(@NotNull CameraInjectionInfo cameraInjectionInfo) {
        cameraInjectionInfo.getClass();
        this.cameraInjectionInfo = cameraInjectionInfo;
    }

    public final void setClientMetaInfo(@NotNull Map<String, String> map) {
        map.getClass();
        this.clientMetaInfo = map;
    }

    public final void setCloningInfo(@NotNull CloningInfo cloningInfo) {
        cloningInfo.getClass();
        this.cloningInfo = cloningInfo;
    }

    public final void setCpuInfo_(CpuInfo cpuInfo) {
        this.cpuInfo_ = cpuInfo;
    }

    public final void setDebuggerInfo_(DebuggerInfo debuggerInfo) {
        this.debuggerInfo_ = debuggerInfo;
    }

    public final void setEi(Ei ei) {
        this.ei = ei;
    }

    public final void setElapsedTime_(Long l2) {
        this.elapsedTime_ = l2;
    }

    public final void setEmulatorDetectedAdvanced(boolean z) {
        this.isEmulatorDetectedAdvanced = z;
    }

    public final void setFingerPrintSensorInfo_(FingerPrintSensorInfo fingerPrintSensorInfo) {
        this.fingerPrintSensorInfo_ = fingerPrintSensorInfo;
    }

    public final void setFlow_(String str) {
        this.flow_ = str;
    }

    public final void setGpuInfo(@NotNull GPUInfo gPUInfo) {
        gPUInfo.getClass();
        this.gpuInfo = gPUInfo;
    }

    public final void setGsfId_(GsfId gsfId) {
        this.gsfId_ = gsfId;
    }

    public final void setH1(Boolean bool) {
        this.h1 = bool;
    }

    public final void setHdi(@NotNull Hdi hdi) {
        hdi.getClass();
        this.hdi = hdi;
    }

    public final void setHookingDetected(Boolean bool) {
        this.hookingDetected = bool;
    }

    public final void setKbulb(List<String> list) {
        this.kbulb = list;
    }

    public final void setKeyStoreKey_(String str) {
        this.keyStoreKey_ = str;
    }

    public final void setLocationInfo_(LocationInfo locationInfo) {
        this.locationInfo_ = locationInfo;
    }

    public final void setMediaDrmId_(MediaDrmId mediaDrmId) {
        this.mediaDrmId_ = mediaDrmId;
    }

    public final void setMemInfo_(MemInfo memInfo) {
        this.memInfo_ = memInfo;
    }

    public final void setMetaData(@NotNull MetaData metaData) {
        metaData.getClass();
        this.metaData = metaData;
    }

    public final void setNce(String str) {
        this.nce = str;
    }

    public final void setNdkInfo_(NdkInfo ndkInfo) {
        this.ndkInfo_ = ndkInfo;
    }

    public final void setNetworkInfo_(NetworkInfo networkInfo) {
        this.networkInfo_ = networkInfo;
    }

    public final void setOsBuildInfo_(OsBuildInfo osBuildInfo) {
        this.osBuildInfo_ = osBuildInfo;
    }

    public final void setPackageManagerInfo_(PackageManagerInfo packageManagerInfo) {
        this.packageManagerInfo_ = packageManagerInfo;
    }

    public final void setPermissionsGranted(@NotNull List<String> list) {
        list.getClass();
        this.permissionsGranted = list;
    }

    public final void setPnh(String str) {
        this.pnh = str;
    }

    public final void setRawParameters(RawParameters rawParameters) {
        this.rawParameters = rawParameters;
    }

    public final void setRemoteControlDetected(Boolean bool) {
        this.remoteControlDetected = bool;
    }

    public final void setRiskyAppsInstalled(@NotNull List<String> list) {
        list.getClass();
        this.riskyAppsInstalled = list;
    }

    public final void setScreenInfo_(ScreenInfoHolder screenInfoHolder) {
        this.screenInfo_ = screenInfoHolder;
    }

    public final void setSdkVersion_(String str) {
        this.sdkVersion_ = str;
    }

    public final void setSessionId_(String str) {
        this.sessionId_ = str;
    }

    public final void setSettingsInfo_(SettingsInfo settingsInfo) {
        this.settingsInfo_ = settingsInfo;
    }

    public final void setSignaturesInfo_(SignaturesInfo signaturesInfo) {
        this.signaturesInfo_ = signaturesInfo;
    }

    public final void setSystemProperties_(SystemProperties systemProperties) {
        this.systemProperties_ = systemProperties;
    }

    public final void setTsH(String str) {
        this.tsH = str;
    }

    public final void setUniqueFileId_(String str) {
        this.uniqueFileId_ = str;
    }

    public final void setUserId_(String str) {
        this.userId_ = str;
    }

    public final void setVirtualOSDetectionInfo(@NotNull VirtualOSDetectionInfo virtualOSDetectionInfo) {
        virtualOSDetectionInfo.getClass();
        this.virtualOSDetectionInfo = virtualOSDetectionInfo;
    }

    public final void setVoiceCallMode_(Integer num) {
        this.voiceCallMode_ = num;
    }

    public final void setWallpaperInfo(@NotNull WallpaperInfo wallpaperInfo) {
        wallpaperInfo.getClass();
        this.wallpaperInfo = wallpaperInfo;
    }

    public final void setWebInfo_(WebInfo webInfo) {
        this.webInfo_ = webInfo;
    }

    public final void setHookingDetected(boolean z) {
        this.isHookingDetected = z;
    }

    public DeviceDataHolder(String str, AndroidId androidId, BatteryInfo batteryInfo, CpuInfo cpuInfo, DebuggerInfo debuggerInfo, Long l2, FingerPrintSensorInfo fingerPrintSensorInfo, String str2, GsfId gsfId, AppSetId appSetId, String str3, LocationInfo locationInfo, MediaDrmId mediaDrmId, String str4, MemInfo memInfo, NdkInfo ndkInfo, NetworkInfo networkInfo, OsBuildInfo osBuildInfo, PackageManagerInfo packageManagerInfo, String str5, String str6, SettingsInfo settingsInfo, SignaturesInfo signaturesInfo, SystemProperties systemProperties, String str7, String str8, WebInfo webInfo, Integer num, String str9, Boolean bool, ScreenInfoHolder screenInfoHolder, RawParameters rawParameters, boolean z, @NotNull MetaData metaData, boolean z2, @NotNull CameraInjectionInfo cameraInjectionInfo, @NotNull AppGuidInfo appGuidInfo, @NotNull WallpaperInfo wallpaperInfo, @NotNull VirtualOSDetectionInfo virtualOSDetectionInfo, @NotNull CloningInfo cloningInfo, @NotNull Map<String, String> map, InstallerSource installerSource, @NotNull List<String> list, @NotNull GPUInfo gPUInfo, @NotNull List<String> list2, List<ApponomicsAppInfo> list3, @NotNull Hdi hdi, Ei ei, BehavioralBiometricsData behavioralBiometricsData, String str10, String str11, String str12, Boolean bool2, List<String> list4, Boolean bool3) {
        metaData.getClass();
        cameraInjectionInfo.getClass();
        appGuidInfo.getClass();
        wallpaperInfo.getClass();
        virtualOSDetectionInfo.getClass();
        cloningInfo.getClass();
        map.getClass();
        list.getClass();
        gPUInfo.getClass();
        list2.getClass();
        hdi.getClass();
        this.advertisingID_ = str;
        this.androidId_ = androidId;
        this.batteryInfo_ = batteryInfo;
        this.cpuInfo_ = cpuInfo;
        this.debuggerInfo_ = debuggerInfo;
        this.elapsedTime_ = l2;
        this.fingerPrintSensorInfo_ = fingerPrintSensorInfo;
        this.flow_ = str2;
        this.gsfId_ = gsfId;
        this.appSetId = appSetId;
        this.keyStoreKey_ = str3;
        this.locationInfo_ = locationInfo;
        this.mediaDrmId_ = mediaDrmId;
        this.tsH = str4;
        this.memInfo_ = memInfo;
        this.ndkInfo_ = ndkInfo;
        this.networkInfo_ = networkInfo;
        this.osBuildInfo_ = osBuildInfo;
        this.packageManagerInfo_ = packageManagerInfo;
        this.sdkVersion_ = str5;
        this.sessionId_ = str6;
        this.settingsInfo_ = settingsInfo;
        this.signaturesInfo_ = signaturesInfo;
        this.systemProperties_ = systemProperties;
        this.uniqueFileId_ = str7;
        this.userId_ = str8;
        this.webInfo_ = webInfo;
        this.voiceCallMode_ = num;
        this.appDirectorypath_ = str9;
        this.remoteControlDetected = bool;
        this.screenInfo_ = screenInfoHolder;
        this.rawParameters = rawParameters;
        this.isHookingDetected = z;
        this.metaData = metaData;
        this.isEmulatorDetectedAdvanced = z2;
        this.cameraInjectionInfo = cameraInjectionInfo;
        this.appGuidInfo = appGuidInfo;
        this.wallpaperInfo = wallpaperInfo;
        this.virtualOSDetectionInfo = virtualOSDetectionInfo;
        this.cloningInfo = cloningInfo;
        this.clientMetaInfo = map;
        this.appInstallerSource = installerSource;
        this.riskyAppsInstalled = list;
        this.gpuInfo = gPUInfo;
        this.permissionsGranted = list2;
        this.apponomicsData = list3;
        this.hdi = hdi;
        this.ei = ei;
        this.bb = behavioralBiometricsData;
        this.cId = str10;
        this.nce = str11;
        this.pnh = str12;
        this.h1 = bool2;
        this.kbulb = list4;
        this.hookingDetected = bool3;
    }

    public DeviceDataHolder() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 8388607, null);
    }
}
