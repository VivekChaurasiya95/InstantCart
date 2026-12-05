package com.bureau.devicefingerprint.models.devicedataholder;

import androidx.appcompat.widget.a1;
import androidx.compose.ui.unit.a;
import com.appsflyer.internal.k;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.juspay.airborne.ota.Constants;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000i\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0003\b\u0086\u0001\b\u0086\b\u0018\u00002\u00020\u0001B¯\u0004\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0016\u001a\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010 \u001a\u0004\u0018\u00010\r\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0005\u0012\u0014\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010#\u0012\b\u0010$\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010'\u001a\u0004\u0018\u00010\r\u0012\b\u0010(\u001a\u0004\u0018\u00010\r\u0012\b\u0010)\u001a\u0004\u0018\u00010\r\u0012\b\u0010*\u001a\u0004\u0018\u00010\r\u0012\b\u0010+\u001a\u0004\u0018\u00010\r\u0012\b\u0010,\u001a\u0004\u0018\u00010\r\u0012\b\u0010-\u001a\u0004\u0018\u00010\r\u0012\b\u0010.\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010/\u001a\u0004\u0018\u00010\r\u0012\b\u00100\u001a\u0004\u0018\u00010\r\u0012\b\u00101\u001a\u0004\u0018\u00010\u0005\u0012\b\u00102\u001a\u0004\u0018\u000103\u0012\b\u00104\u001a\u0004\u0018\u00010\u0005\u0012\b\u00105\u001a\u0004\u0018\u00010\r\u0012\b\u00106\u001a\u0004\u0018\u00010\u0005\u0012\b\u00107\u001a\u0004\u0018\u00010\u001b\u0012\u000e\u00108\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u000109\u0012\b\u0010:\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010;\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010<\u001a\u0004\u0018\u00010\r\u0012\b\u0010=\u001a\u0004\u0018\u00010\r\u0012\b\u0010>\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010?\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010@\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010A\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010B\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010C\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010DJ\f\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\f\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0002\u0010XJ\f\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0012\u0010\u0089\u0001\u001a\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u0017HÆ\u0003J\u0011\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0002\u0010_J\u0011\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u001bHÆ\u0003¢\u0006\u0002\u0010bJ\u0011\u0010\u008c\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010PJ\u0011\u0010\u008d\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010PJ\f\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0002\u0010_J\u0011\u0010\u0091\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010PJ\f\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0018\u0010\u0093\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010#HÆ\u0003J\u0011\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u001bHÆ\u0003¢\u0006\u0002\u0010bJ\f\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0002\u0010XJ\u0011\u0010\u0097\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010PJ\u0011\u0010\u0098\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010PJ\u0011\u0010\u0099\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010PJ\f\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u009b\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010PJ\u0011\u0010\u009c\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010PJ\u0011\u0010\u009d\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010PJ\u0011\u0010\u009e\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010PJ\f\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010 \u0001\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010PJ\u0011\u0010¡\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010PJ\f\u0010¢\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010£\u0001\u001a\u0004\u0018\u000103HÆ\u0003J\f\u0010¤\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\f\u0010¥\u0001\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0011\u0010¦\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010PJ\f\u0010§\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010¨\u0001\u001a\u0004\u0018\u00010\u001bHÆ\u0003¢\u0006\u0002\u0010bJ\u0012\u0010©\u0001\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u000109HÆ\u0003J\f\u0010ª\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010«\u0001\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0002\u0010_J\u0011\u0010¬\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010PJ\u0011\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010PJ\f\u0010®\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010¯\u0001\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0002\u0010XJ\f\u0010°\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010±\u0001\u001a\u0004\u0018\u00010\u001bHÆ\u0003¢\u0006\u0002\u0010bJ\u0011\u0010²\u0001\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0002\u0010XJ\f\u0010³\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010´\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010PJ\f\u0010µ\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010¶\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010PJ\u0011\u0010·\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010PJ\u0011\u0010¸\u0001\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010PJ¤\u0005\u0010¹\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0016\u001a\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010#2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\r2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\r2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u00102\u001a\u0004\u0018\u0001032\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u00105\u001a\u0004\u0018\u00010\r2\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u001b2\u0010\b\u0002\u00108\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001092\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010?\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010B\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010C\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0003\u0010º\u0001J\u0015\u0010»\u0001\u001a\u00020\r2\t\u0010¼\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\n\u0010½\u0001\u001a\u00020\u0014HÖ\u0001J\n\u0010¾\u0001\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bE\u0010FR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bG\u0010HR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bK\u0010LR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bM\u0010HR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bN\u0010HR\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010Q\u001a\u0004\bO\u0010PR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010Q\u001a\u0004\bR\u0010PR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010Q\u001a\u0004\bS\u0010PR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\bT\u0010UR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bV\u0010HR\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\n\n\u0002\u0010Y\u001a\u0004\bW\u0010XR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010HR\u0019\u0010\u0016\u001a\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u0017¢\u0006\b\n\u0000\u001a\u0004\b[\u0010UR\u001f\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010#¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010]R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\n\n\u0002\u0010`\u001a\u0004\b^\u0010_R\u0015\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\n\n\u0002\u0010c\u001a\u0004\ba\u0010bR\u0015\u0010\u001c\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010Q\u001a\u0004\bd\u0010PR\u0015\u0010\u001d\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010Q\u001a\u0004\be\u0010PR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bf\u0010HR\u0015\u0010\u001f\u001a\u0004\u0018\u00010\u0019¢\u0006\n\n\u0002\u0010`\u001a\u0004\bg\u0010_R\u0015\u0010 \u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010Q\u001a\u0004\bh\u0010PR\u0013\u0010!\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bi\u0010HR\u0015\u0010$\u001a\u0004\u0018\u00010\u001b¢\u0006\n\n\u0002\u0010c\u001a\u0004\bj\u0010bR\u0013\u0010%\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bk\u0010HR\u0015\u0010&\u001a\u0004\u0018\u00010\u0014¢\u0006\n\n\u0002\u0010Y\u001a\u0004\bl\u0010XR\u0015\u0010'\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010Q\u001a\u0004\bm\u0010PR\u0015\u0010(\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010Q\u001a\u0004\b(\u0010PR\u0015\u0010)\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010Q\u001a\u0004\b)\u0010PR\u0015\u0010*\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010Q\u001a\u0004\b*\u0010PR\u0015\u0010+\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010Q\u001a\u0004\b+\u0010PR\u0015\u0010,\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010Q\u001a\u0004\b,\u0010PR\u0015\u0010-\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010Q\u001a\u0004\b-\u0010PR\u0013\u0010.\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bn\u0010HR\u0015\u0010/\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010Q\u001a\u0004\bo\u0010PR\u0015\u00100\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010Q\u001a\u0004\bp\u0010PR\u0013\u00101\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bq\u0010HR\u0013\u00102\u001a\u0004\u0018\u000103¢\u0006\b\n\u0000\u001a\u0004\br\u0010sR\u0013\u00104\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bt\u0010HR\u0015\u00105\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010Q\u001a\u0004\bu\u0010PR\u0013\u00106\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bv\u0010HR\u0015\u00107\u001a\u0004\u0018\u00010\u001b¢\u0006\n\n\u0002\u0010c\u001a\u0004\bw\u0010bR\u0019\u00108\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u000109¢\u0006\b\n\u0000\u001a\u0004\bx\u0010yR\u0013\u0010:\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\bz\u0010HR\u0015\u0010;\u001a\u0004\u0018\u00010\u0019¢\u0006\n\n\u0002\u0010`\u001a\u0004\b{\u0010_R\u0015\u0010<\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010Q\u001a\u0004\b|\u0010PR\u0015\u0010=\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010Q\u001a\u0004\b}\u0010PR\u0013\u0010>\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b~\u0010HR\u0015\u0010?\u001a\u0004\u0018\u00010\u0014¢\u0006\n\n\u0002\u0010Y\u001a\u0004\b\u007f\u0010XR\u0016\u0010@\u001a\u0004\u0018\u00010\u001b¢\u0006\u000b\n\u0002\u0010c\u001a\u0005\b\u0080\u0001\u0010bR\u0016\u0010A\u001a\u0004\u0018\u00010\u0014¢\u0006\u000b\n\u0002\u0010Y\u001a\u0005\b\u0081\u0001\u0010XR\u0014\u0010B\u001a\u0004\u0018\u00010\u0005¢\u0006\t\n\u0000\u001a\u0005\b\u0082\u0001\u0010HR\u0016\u0010C\u001a\u0004\u0018\u00010\r¢\u0006\u000b\n\u0002\u0010Q\u001a\u0005\b\u0083\u0001\u0010P¨\u0006¿\u0001"}, d2 = {"Lcom/bureau/devicefingerprint/models/devicedataholder/Insights;", "", "GPSLocation", "Lcom/bureau/devicefingerprint/models/devicedataholder/GPSLocation;", "IP", "", "IPLocation", "Lcom/bureau/devicefingerprint/models/devicedataholder/IPLocation;", "IPSecurity", "Lcom/bureau/devicefingerprint/models/devicedataholder/IPSecurity;", "IPType", "OS", "accessibilityEnabled", "", "adbConnected", "adbEnabled", "appCategoryBreakup", "Lcom/bureau/devicefingerprint/models/devicedataholder/AppCategoryBreakup;", "appInstallerSource", "appProfileRisk", "", "behaviouralRiskLevel", "categoryScores", "Lcom/bureau/devicefingerprint/models/devicedataholder/CategoryScores;", "confidenceScore", "", "createdAt", "", "debuggable", "developerMode", "deviceRiskLevel", "deviceRiskScore", "emulator", "factoryResetRisk", "clientMetaInfo", "", "factoryResetTime", AnalyticsAttribute.APP_EXIT_FINGERPRINT_ATTRIBUTE, "firstSeenDays", "googlePlayStoreInstall", "isAppCloned", "isAppTampered", "isDebuggingEnabled", "isHookingDetected", "isOEMUnlockAllowed", "isSimPresent", PaymentConstants.MERCHANT_ID_CAMEL, "mitmAttackDetected", "mockgps", "model", "networkInformation", "Lcom/bureau/devicefingerprint/models/devicedataholder/NetworkInformation;", Constants.PACKAGE_DIR_NAME, "remoteDesktop", "requestId", "requestTimestamp", "riskCauses", "", "riskLevel", "riskScore", "rooted", "screenSharing", "sessionId", "statusCode", "timestamp", "totalUniqueUserId", AnalyticsAttribute.USER_ID_ATTRIBUTE, "voiceCallDetected", "(Lcom/bureau/devicefingerprint/models/devicedataholder/GPSLocation;Ljava/lang/String;Lcom/bureau/devicefingerprint/models/devicedataholder/IPLocation;Lcom/bureau/devicefingerprint/models/devicedataholder/IPSecurity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/bureau/devicefingerprint/models/devicedataholder/AppCategoryBreakup;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lcom/bureau/devicefingerprint/models/devicedataholder/AppCategoryBreakup;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lcom/bureau/devicefingerprint/models/devicedataholder/NetworkInformation;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;)V", "getGPSLocation", "()Lcom/bureau/devicefingerprint/models/devicedataholder/GPSLocation;", "getIP", "()Ljava/lang/String;", "getIPLocation", "()Lcom/bureau/devicefingerprint/models/devicedataholder/IPLocation;", "getIPSecurity", "()Lcom/bureau/devicefingerprint/models/devicedataholder/IPSecurity;", "getIPType", "getOS", "getAccessibilityEnabled", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getAdbConnected", "getAdbEnabled", "getAppCategoryBreakup", "()Lcom/bureau/devicefingerprint/models/devicedataholder/AppCategoryBreakup;", "getAppInstallerSource", "getAppProfileRisk", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBehaviouralRiskLevel", "getCategoryScores", "getClientMetaInfo", "()Ljava/util/Map;", "getConfidenceScore", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getCreatedAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getDebuggable", "getDeveloperMode", "getDeviceRiskLevel", "getDeviceRiskScore", "getEmulator", "getFactoryResetRisk", "getFactoryResetTime", "getFingerprint", "getFirstSeenDays", "getGooglePlayStoreInstall", "getMerchantId", "getMitmAttackDetected", "getMockgps", "getModel", "getNetworkInformation", "()Lcom/bureau/devicefingerprint/models/devicedataholder/NetworkInformation;", "getPackage", "getRemoteDesktop", "getRequestId", "getRequestTimestamp", "getRiskCauses", "()Ljava/util/List;", "getRiskLevel", "getRiskScore", "getRooted", "getScreenSharing", "getSessionId", "getStatusCode", "getTimestamp", "getTotalUniqueUserId", "getUserId", "getVoiceCallDetected", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component4", "component40", "component41", "component42", "component43", "component44", "component45", "component46", "component47", "component48", "component49", "component5", "component50", "component51", "component52", "component53", "component6", "component7", "component8", "component9", "copy", "(Lcom/bureau/devicefingerprint/models/devicedataholder/GPSLocation;Ljava/lang/String;Lcom/bureau/devicefingerprint/models/devicedataholder/IPLocation;Lcom/bureau/devicefingerprint/models/devicedataholder/IPSecurity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/bureau/devicefingerprint/models/devicedataholder/AppCategoryBreakup;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lcom/bureau/devicefingerprint/models/devicedataholder/AppCategoryBreakup;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lcom/bureau/devicefingerprint/models/devicedataholder/NetworkInformation;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/bureau/devicefingerprint/models/devicedataholder/Insights;", "equals", "other", "hashCode", "toString", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class Insights {
    private final GPSLocation GPSLocation;
    private final String IP;
    private final IPLocation IPLocation;
    private final IPSecurity IPSecurity;
    private final String IPType;
    private final String OS;
    private final Boolean accessibilityEnabled;
    private final Boolean adbConnected;
    private final Boolean adbEnabled;
    private final AppCategoryBreakup appCategoryBreakup;
    private final String appInstallerSource;
    private final Integer appProfileRisk;
    private final String behaviouralRiskLevel;
    private final AppCategoryBreakup categoryScores;
    private final Map<String, String> clientMetaInfo;
    private final Double confidenceScore;
    private final Long createdAt;
    private final Boolean debuggable;
    private final Boolean developerMode;
    private final String deviceRiskLevel;
    private final Double deviceRiskScore;
    private final Boolean emulator;
    private final String factoryResetRisk;
    private final Long factoryResetTime;
    private final String fingerprint;
    private final Integer firstSeenDays;
    private final Boolean googlePlayStoreInstall;
    private final Boolean isAppCloned;
    private final Boolean isAppTampered;
    private final Boolean isDebuggingEnabled;
    private final Boolean isHookingDetected;
    private final Boolean isOEMUnlockAllowed;
    private final Boolean isSimPresent;
    private final String merchantId;
    private final Boolean mitmAttackDetected;
    private final Boolean mockgps;
    private final String model;
    private final NetworkInformation networkInformation;
    private final String package;
    private final Boolean remoteDesktop;
    private final String requestId;
    private final Long requestTimestamp;
    private final List<String> riskCauses;
    private final String riskLevel;
    private final Double riskScore;
    private final Boolean rooted;
    private final Boolean screenSharing;
    private final String sessionId;
    private final Integer statusCode;
    private final Long timestamp;
    private final Integer totalUniqueUserId;
    private final String userId;
    private final Boolean voiceCallDetected;

    public Insights(GPSLocation gPSLocation, String str, IPLocation iPLocation, IPSecurity iPSecurity, String str2, String str3, Boolean bool, Boolean bool2, Boolean bool3, AppCategoryBreakup appCategoryBreakup, String str4, Integer num, String str5, AppCategoryBreakup appCategoryBreakup2, Double d2, Long l2, Boolean bool4, Boolean bool5, String str6, Double d3, Boolean bool6, String str7, Map<String, String> map, Long l3, String str8, Integer num2, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, Boolean bool11, Boolean bool12, Boolean bool13, String str9, Boolean bool14, Boolean bool15, String str10, NetworkInformation networkInformation, String str11, Boolean bool16, String str12, Long l4, List<String> list, String str13, Double d4, Boolean bool17, Boolean bool18, String str14, Integer num3, Long l5, Integer num4, String str15, Boolean bool19) {
        this.GPSLocation = gPSLocation;
        this.IP = str;
        this.IPLocation = iPLocation;
        this.IPSecurity = iPSecurity;
        this.IPType = str2;
        this.OS = str3;
        this.accessibilityEnabled = bool;
        this.adbConnected = bool2;
        this.adbEnabled = bool3;
        this.appCategoryBreakup = appCategoryBreakup;
        this.appInstallerSource = str4;
        this.appProfileRisk = num;
        this.behaviouralRiskLevel = str5;
        this.categoryScores = appCategoryBreakup2;
        this.confidenceScore = d2;
        this.createdAt = l2;
        this.debuggable = bool4;
        this.developerMode = bool5;
        this.deviceRiskLevel = str6;
        this.deviceRiskScore = d3;
        this.emulator = bool6;
        this.factoryResetRisk = str7;
        this.clientMetaInfo = map;
        this.factoryResetTime = l3;
        this.fingerprint = str8;
        this.firstSeenDays = num2;
        this.googlePlayStoreInstall = bool7;
        this.isAppCloned = bool8;
        this.isAppTampered = bool9;
        this.isDebuggingEnabled = bool10;
        this.isHookingDetected = bool11;
        this.isOEMUnlockAllowed = bool12;
        this.isSimPresent = bool13;
        this.merchantId = str9;
        this.mitmAttackDetected = bool14;
        this.mockgps = bool15;
        this.model = str10;
        this.networkInformation = networkInformation;
        this.package = str11;
        this.remoteDesktop = bool16;
        this.requestId = str12;
        this.requestTimestamp = l4;
        this.riskCauses = list;
        this.riskLevel = str13;
        this.riskScore = d4;
        this.rooted = bool17;
        this.screenSharing = bool18;
        this.sessionId = str14;
        this.statusCode = num3;
        this.timestamp = l5;
        this.totalUniqueUserId = num4;
        this.userId = str15;
        this.voiceCallDetected = bool19;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GPSLocation getGPSLocation() {
        return this.GPSLocation;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final AppCategoryBreakup getAppCategoryBreakup() {
        return this.appCategoryBreakup;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getAppInstallerSource() {
        return this.appInstallerSource;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Integer getAppProfileRisk() {
        return this.appProfileRisk;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getBehaviouralRiskLevel() {
        return this.behaviouralRiskLevel;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final AppCategoryBreakup getCategoryScores() {
        return this.categoryScores;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Double getConfidenceScore() {
        return this.confidenceScore;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Boolean getDebuggable() {
        return this.debuggable;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Boolean getDeveloperMode() {
        return this.developerMode;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getDeviceRiskLevel() {
        return this.deviceRiskLevel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIP() {
        return this.IP;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Double getDeviceRiskScore() {
        return this.deviceRiskScore;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Boolean getEmulator() {
        return this.emulator;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getFactoryResetRisk() {
        return this.factoryResetRisk;
    }

    public final Map<String, String> component23() {
        return this.clientMetaInfo;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final Long getFactoryResetTime() {
        return this.factoryResetTime;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getFingerprint() {
        return this.fingerprint;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final Integer getFirstSeenDays() {
        return this.firstSeenDays;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final Boolean getGooglePlayStoreInstall() {
        return this.googlePlayStoreInstall;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final Boolean getIsAppCloned() {
        return this.isAppCloned;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final Boolean getIsAppTampered() {
        return this.isAppTampered;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final IPLocation getIPLocation() {
        return this.IPLocation;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final Boolean getIsDebuggingEnabled() {
        return this.isDebuggingEnabled;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final Boolean getIsHookingDetected() {
        return this.isHookingDetected;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final Boolean getIsOEMUnlockAllowed() {
        return this.isOEMUnlockAllowed;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final Boolean getIsSimPresent() {
        return this.isSimPresent;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final String getMerchantId() {
        return this.merchantId;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final Boolean getMitmAttackDetected() {
        return this.mitmAttackDetected;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final Boolean getMockgps() {
        return this.mockgps;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component38, reason: from getter */
    public final NetworkInformation getNetworkInformation() {
        return this.networkInformation;
    }

    /* JADX INFO: renamed from: component39, reason: from getter */
    public final String getPackage() {
        return this.package;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final IPSecurity getIPSecurity() {
        return this.IPSecurity;
    }

    /* JADX INFO: renamed from: component40, reason: from getter */
    public final Boolean getRemoteDesktop() {
        return this.remoteDesktop;
    }

    /* JADX INFO: renamed from: component41, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: component42, reason: from getter */
    public final Long getRequestTimestamp() {
        return this.requestTimestamp;
    }

    public final List<String> component43() {
        return this.riskCauses;
    }

    /* JADX INFO: renamed from: component44, reason: from getter */
    public final String getRiskLevel() {
        return this.riskLevel;
    }

    /* JADX INFO: renamed from: component45, reason: from getter */
    public final Double getRiskScore() {
        return this.riskScore;
    }

    /* JADX INFO: renamed from: component46, reason: from getter */
    public final Boolean getRooted() {
        return this.rooted;
    }

    /* JADX INFO: renamed from: component47, reason: from getter */
    public final Boolean getScreenSharing() {
        return this.screenSharing;
    }

    /* JADX INFO: renamed from: component48, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component49, reason: from getter */
    public final Integer getStatusCode() {
        return this.statusCode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getIPType() {
        return this.IPType;
    }

    /* JADX INFO: renamed from: component50, reason: from getter */
    public final Long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component51, reason: from getter */
    public final Integer getTotalUniqueUserId() {
        return this.totalUniqueUserId;
    }

    /* JADX INFO: renamed from: component52, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component53, reason: from getter */
    public final Boolean getVoiceCallDetected() {
        return this.voiceCallDetected;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getOS() {
        return this.OS;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getAccessibilityEnabled() {
        return this.accessibilityEnabled;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getAdbConnected() {
        return this.adbConnected;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getAdbEnabled() {
        return this.adbEnabled;
    }

    @NotNull
    public final Insights copy(GPSLocation GPSLocation, String IP, IPLocation IPLocation, IPSecurity IPSecurity, String IPType, String OS, Boolean accessibilityEnabled, Boolean adbConnected, Boolean adbEnabled, AppCategoryBreakup appCategoryBreakup, String appInstallerSource, Integer appProfileRisk, String behaviouralRiskLevel, AppCategoryBreakup categoryScores, Double confidenceScore, Long createdAt, Boolean debuggable, Boolean developerMode, String deviceRiskLevel, Double deviceRiskScore, Boolean emulator, String factoryResetRisk, Map<String, String> clientMetaInfo, Long factoryResetTime, String fingerprint, Integer firstSeenDays, Boolean googlePlayStoreInstall, Boolean isAppCloned, Boolean isAppTampered, Boolean isDebuggingEnabled, Boolean isHookingDetected, Boolean isOEMUnlockAllowed, Boolean isSimPresent, String merchantId, Boolean mitmAttackDetected, Boolean mockgps, String model, NetworkInformation networkInformation, String str, Boolean remoteDesktop, String requestId, Long requestTimestamp, List<String> riskCauses, String riskLevel, Double riskScore, Boolean rooted, Boolean screenSharing, String sessionId, Integer statusCode, Long timestamp, Integer totalUniqueUserId, String userId, Boolean voiceCallDetected) {
        return new Insights(GPSLocation, IP, IPLocation, IPSecurity, IPType, OS, accessibilityEnabled, adbConnected, adbEnabled, appCategoryBreakup, appInstallerSource, appProfileRisk, behaviouralRiskLevel, categoryScores, confidenceScore, createdAt, debuggable, developerMode, deviceRiskLevel, deviceRiskScore, emulator, factoryResetRisk, clientMetaInfo, factoryResetTime, fingerprint, firstSeenDays, googlePlayStoreInstall, isAppCloned, isAppTampered, isDebuggingEnabled, isHookingDetected, isOEMUnlockAllowed, isSimPresent, merchantId, mitmAttackDetected, mockgps, model, networkInformation, str, remoteDesktop, requestId, requestTimestamp, riskCauses, riskLevel, riskScore, rooted, screenSharing, sessionId, statusCode, timestamp, totalUniqueUserId, userId, voiceCallDetected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Insights)) {
            return false;
        }
        Insights insights = (Insights) other;
        return Intrinsics.e(this.GPSLocation, insights.GPSLocation) && Intrinsics.e(this.IP, insights.IP) && Intrinsics.e(this.IPLocation, insights.IPLocation) && Intrinsics.e(this.IPSecurity, insights.IPSecurity) && Intrinsics.e(this.IPType, insights.IPType) && Intrinsics.e(this.OS, insights.OS) && Intrinsics.e(this.accessibilityEnabled, insights.accessibilityEnabled) && Intrinsics.e(this.adbConnected, insights.adbConnected) && Intrinsics.e(this.adbEnabled, insights.adbEnabled) && Intrinsics.e(this.appCategoryBreakup, insights.appCategoryBreakup) && Intrinsics.e(this.appInstallerSource, insights.appInstallerSource) && Intrinsics.e(this.appProfileRisk, insights.appProfileRisk) && Intrinsics.e(this.behaviouralRiskLevel, insights.behaviouralRiskLevel) && Intrinsics.e(this.categoryScores, insights.categoryScores) && Intrinsics.e(this.confidenceScore, insights.confidenceScore) && Intrinsics.e(this.createdAt, insights.createdAt) && Intrinsics.e(this.debuggable, insights.debuggable) && Intrinsics.e(this.developerMode, insights.developerMode) && Intrinsics.e(this.deviceRiskLevel, insights.deviceRiskLevel) && Intrinsics.e(this.deviceRiskScore, insights.deviceRiskScore) && Intrinsics.e(this.emulator, insights.emulator) && Intrinsics.e(this.factoryResetRisk, insights.factoryResetRisk) && Intrinsics.e(this.clientMetaInfo, insights.clientMetaInfo) && Intrinsics.e(this.factoryResetTime, insights.factoryResetTime) && Intrinsics.e(this.fingerprint, insights.fingerprint) && Intrinsics.e(this.firstSeenDays, insights.firstSeenDays) && Intrinsics.e(this.googlePlayStoreInstall, insights.googlePlayStoreInstall) && Intrinsics.e(this.isAppCloned, insights.isAppCloned) && Intrinsics.e(this.isAppTampered, insights.isAppTampered) && Intrinsics.e(this.isDebuggingEnabled, insights.isDebuggingEnabled) && Intrinsics.e(this.isHookingDetected, insights.isHookingDetected) && Intrinsics.e(this.isOEMUnlockAllowed, insights.isOEMUnlockAllowed) && Intrinsics.e(this.isSimPresent, insights.isSimPresent) && Intrinsics.e(this.merchantId, insights.merchantId) && Intrinsics.e(this.mitmAttackDetected, insights.mitmAttackDetected) && Intrinsics.e(this.mockgps, insights.mockgps) && Intrinsics.e(this.model, insights.model) && Intrinsics.e(this.networkInformation, insights.networkInformation) && Intrinsics.e(this.package, insights.package) && Intrinsics.e(this.remoteDesktop, insights.remoteDesktop) && Intrinsics.e(this.requestId, insights.requestId) && Intrinsics.e(this.requestTimestamp, insights.requestTimestamp) && Intrinsics.e(this.riskCauses, insights.riskCauses) && Intrinsics.e(this.riskLevel, insights.riskLevel) && Intrinsics.e(this.riskScore, insights.riskScore) && Intrinsics.e(this.rooted, insights.rooted) && Intrinsics.e(this.screenSharing, insights.screenSharing) && Intrinsics.e(this.sessionId, insights.sessionId) && Intrinsics.e(this.statusCode, insights.statusCode) && Intrinsics.e(this.timestamp, insights.timestamp) && Intrinsics.e(this.totalUniqueUserId, insights.totalUniqueUserId) && Intrinsics.e(this.userId, insights.userId) && Intrinsics.e(this.voiceCallDetected, insights.voiceCallDetected);
    }

    public final Boolean getAccessibilityEnabled() {
        return this.accessibilityEnabled;
    }

    public final Boolean getAdbConnected() {
        return this.adbConnected;
    }

    public final Boolean getAdbEnabled() {
        return this.adbEnabled;
    }

    public final AppCategoryBreakup getAppCategoryBreakup() {
        return this.appCategoryBreakup;
    }

    public final String getAppInstallerSource() {
        return this.appInstallerSource;
    }

    public final Integer getAppProfileRisk() {
        return this.appProfileRisk;
    }

    public final String getBehaviouralRiskLevel() {
        return this.behaviouralRiskLevel;
    }

    public final AppCategoryBreakup getCategoryScores() {
        return this.categoryScores;
    }

    public final Map<String, String> getClientMetaInfo() {
        return this.clientMetaInfo;
    }

    public final Double getConfidenceScore() {
        return this.confidenceScore;
    }

    public final Long getCreatedAt() {
        return this.createdAt;
    }

    public final Boolean getDebuggable() {
        return this.debuggable;
    }

    public final Boolean getDeveloperMode() {
        return this.developerMode;
    }

    public final String getDeviceRiskLevel() {
        return this.deviceRiskLevel;
    }

    public final Double getDeviceRiskScore() {
        return this.deviceRiskScore;
    }

    public final Boolean getEmulator() {
        return this.emulator;
    }

    public final String getFactoryResetRisk() {
        return this.factoryResetRisk;
    }

    public final Long getFactoryResetTime() {
        return this.factoryResetTime;
    }

    public final String getFingerprint() {
        return this.fingerprint;
    }

    public final Integer getFirstSeenDays() {
        return this.firstSeenDays;
    }

    public final GPSLocation getGPSLocation() {
        return this.GPSLocation;
    }

    public final Boolean getGooglePlayStoreInstall() {
        return this.googlePlayStoreInstall;
    }

    public final String getIP() {
        return this.IP;
    }

    public final IPLocation getIPLocation() {
        return this.IPLocation;
    }

    public final IPSecurity getIPSecurity() {
        return this.IPSecurity;
    }

    public final String getIPType() {
        return this.IPType;
    }

    public final String getMerchantId() {
        return this.merchantId;
    }

    public final Boolean getMitmAttackDetected() {
        return this.mitmAttackDetected;
    }

    public final Boolean getMockgps() {
        return this.mockgps;
    }

    public final String getModel() {
        return this.model;
    }

    public final NetworkInformation getNetworkInformation() {
        return this.networkInformation;
    }

    public final String getOS() {
        return this.OS;
    }

    public final String getPackage() {
        return this.package;
    }

    public final Boolean getRemoteDesktop() {
        return this.remoteDesktop;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final Long getRequestTimestamp() {
        return this.requestTimestamp;
    }

    public final List<String> getRiskCauses() {
        return this.riskCauses;
    }

    public final String getRiskLevel() {
        return this.riskLevel;
    }

    public final Double getRiskScore() {
        return this.riskScore;
    }

    public final Boolean getRooted() {
        return this.rooted;
    }

    public final Boolean getScreenSharing() {
        return this.screenSharing;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final Long getTimestamp() {
        return this.timestamp;
    }

    public final Integer getTotalUniqueUserId() {
        return this.totalUniqueUserId;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final Boolean getVoiceCallDetected() {
        return this.voiceCallDetected;
    }

    public int hashCode() {
        GPSLocation gPSLocation = this.GPSLocation;
        int iHashCode = (gPSLocation == null ? 0 : gPSLocation.hashCode()) * 31;
        String str = this.IP;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        IPLocation iPLocation = this.IPLocation;
        int iHashCode3 = (iHashCode2 + (iPLocation == null ? 0 : iPLocation.hashCode())) * 31;
        IPSecurity iPSecurity = this.IPSecurity;
        int iHashCode4 = (iHashCode3 + (iPSecurity == null ? 0 : iPSecurity.hashCode())) * 31;
        String str2 = this.IPType;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.OS;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.accessibilityEnabled;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.adbConnected;
        int iHashCode8 = (iHashCode7 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.adbEnabled;
        int iHashCode9 = (iHashCode8 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        AppCategoryBreakup appCategoryBreakup = this.appCategoryBreakup;
        int iHashCode10 = (iHashCode9 + (appCategoryBreakup == null ? 0 : appCategoryBreakup.hashCode())) * 31;
        String str4 = this.appInstallerSource;
        int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.appProfileRisk;
        int iHashCode12 = (iHashCode11 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.behaviouralRiskLevel;
        int iHashCode13 = (iHashCode12 + (str5 == null ? 0 : str5.hashCode())) * 31;
        AppCategoryBreakup appCategoryBreakup2 = this.categoryScores;
        int iHashCode14 = (iHashCode13 + (appCategoryBreakup2 == null ? 0 : appCategoryBreakup2.hashCode())) * 31;
        Double d2 = this.confidenceScore;
        int iHashCode15 = (iHashCode14 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Long l2 = this.createdAt;
        int iHashCode16 = (iHashCode15 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Boolean bool4 = this.debuggable;
        int iHashCode17 = (iHashCode16 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.developerMode;
        int iHashCode18 = (iHashCode17 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        String str6 = this.deviceRiskLevel;
        int iHashCode19 = (iHashCode18 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Double d3 = this.deviceRiskScore;
        int iHashCode20 = (iHashCode19 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Boolean bool6 = this.emulator;
        int iHashCode21 = (iHashCode20 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        String str7 = this.factoryResetRisk;
        int iHashCode22 = (iHashCode21 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Map<String, String> map = this.clientMetaInfo;
        int iHashCode23 = (iHashCode22 + (map == null ? 0 : map.hashCode())) * 31;
        Long l3 = this.factoryResetTime;
        int iHashCode24 = (iHashCode23 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str8 = this.fingerprint;
        int iHashCode25 = (iHashCode24 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num2 = this.firstSeenDays;
        int iHashCode26 = (iHashCode25 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool7 = this.googlePlayStoreInstall;
        int iHashCode27 = (iHashCode26 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        Boolean bool8 = this.isAppCloned;
        int iHashCode28 = (iHashCode27 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
        Boolean bool9 = this.isAppTampered;
        int iHashCode29 = (iHashCode28 + (bool9 == null ? 0 : bool9.hashCode())) * 31;
        Boolean bool10 = this.isDebuggingEnabled;
        int iHashCode30 = (iHashCode29 + (bool10 == null ? 0 : bool10.hashCode())) * 31;
        Boolean bool11 = this.isHookingDetected;
        int iHashCode31 = (iHashCode30 + (bool11 == null ? 0 : bool11.hashCode())) * 31;
        Boolean bool12 = this.isOEMUnlockAllowed;
        int iHashCode32 = (iHashCode31 + (bool12 == null ? 0 : bool12.hashCode())) * 31;
        Boolean bool13 = this.isSimPresent;
        int iHashCode33 = (iHashCode32 + (bool13 == null ? 0 : bool13.hashCode())) * 31;
        String str9 = this.merchantId;
        int iHashCode34 = (iHashCode33 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Boolean bool14 = this.mitmAttackDetected;
        int iHashCode35 = (iHashCode34 + (bool14 == null ? 0 : bool14.hashCode())) * 31;
        Boolean bool15 = this.mockgps;
        int iHashCode36 = (iHashCode35 + (bool15 == null ? 0 : bool15.hashCode())) * 31;
        String str10 = this.model;
        int iHashCode37 = (iHashCode36 + (str10 == null ? 0 : str10.hashCode())) * 31;
        NetworkInformation networkInformation = this.networkInformation;
        int iHashCode38 = (iHashCode37 + (networkInformation == null ? 0 : networkInformation.hashCode())) * 31;
        String str11 = this.package;
        int iHashCode39 = (iHashCode38 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Boolean bool16 = this.remoteDesktop;
        int iHashCode40 = (iHashCode39 + (bool16 == null ? 0 : bool16.hashCode())) * 31;
        String str12 = this.requestId;
        int iHashCode41 = (iHashCode40 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Long l4 = this.requestTimestamp;
        int iHashCode42 = (iHashCode41 + (l4 == null ? 0 : l4.hashCode())) * 31;
        List<String> list = this.riskCauses;
        int iHashCode43 = (iHashCode42 + (list == null ? 0 : list.hashCode())) * 31;
        String str13 = this.riskLevel;
        int iHashCode44 = (iHashCode43 + (str13 == null ? 0 : str13.hashCode())) * 31;
        Double d4 = this.riskScore;
        int iHashCode45 = (iHashCode44 + (d4 == null ? 0 : d4.hashCode())) * 31;
        Boolean bool17 = this.rooted;
        int iHashCode46 = (iHashCode45 + (bool17 == null ? 0 : bool17.hashCode())) * 31;
        Boolean bool18 = this.screenSharing;
        int iHashCode47 = (iHashCode46 + (bool18 == null ? 0 : bool18.hashCode())) * 31;
        String str14 = this.sessionId;
        int iHashCode48 = (iHashCode47 + (str14 == null ? 0 : str14.hashCode())) * 31;
        Integer num3 = this.statusCode;
        int iHashCode49 = (iHashCode48 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Long l5 = this.timestamp;
        int iHashCode50 = (iHashCode49 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Integer num4 = this.totalUniqueUserId;
        int iHashCode51 = (iHashCode50 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str15 = this.userId;
        int iHashCode52 = (iHashCode51 + (str15 == null ? 0 : str15.hashCode())) * 31;
        Boolean bool19 = this.voiceCallDetected;
        return iHashCode52 + (bool19 != null ? bool19.hashCode() : 0);
    }

    public final Boolean isAppCloned() {
        return this.isAppCloned;
    }

    public final Boolean isAppTampered() {
        return this.isAppTampered;
    }

    public final Boolean isDebuggingEnabled() {
        return this.isDebuggingEnabled;
    }

    public final Boolean isHookingDetected() {
        return this.isHookingDetected;
    }

    public final Boolean isOEMUnlockAllowed() {
        return this.isOEMUnlockAllowed;
    }

    public final Boolean isSimPresent() {
        return this.isSimPresent;
    }

    @NotNull
    public String toString() {
        GPSLocation gPSLocation = this.GPSLocation;
        String str = this.IP;
        IPLocation iPLocation = this.IPLocation;
        IPSecurity iPSecurity = this.IPSecurity;
        String str2 = this.IPType;
        String str3 = this.OS;
        Boolean bool = this.accessibilityEnabled;
        Boolean bool2 = this.adbConnected;
        Boolean bool3 = this.adbEnabled;
        AppCategoryBreakup appCategoryBreakup = this.appCategoryBreakup;
        String str4 = this.appInstallerSource;
        Integer num = this.appProfileRisk;
        String str5 = this.behaviouralRiskLevel;
        AppCategoryBreakup appCategoryBreakup2 = this.categoryScores;
        Double d2 = this.confidenceScore;
        Long l2 = this.createdAt;
        Boolean bool4 = this.debuggable;
        Boolean bool5 = this.developerMode;
        String str6 = this.deviceRiskLevel;
        Double d3 = this.deviceRiskScore;
        Boolean bool6 = this.emulator;
        String str7 = this.factoryResetRisk;
        Map<String, String> map = this.clientMetaInfo;
        Long l3 = this.factoryResetTime;
        String str8 = this.fingerprint;
        Integer num2 = this.firstSeenDays;
        Boolean bool7 = this.googlePlayStoreInstall;
        Boolean bool8 = this.isAppCloned;
        Boolean bool9 = this.isAppTampered;
        Boolean bool10 = this.isDebuggingEnabled;
        Boolean bool11 = this.isHookingDetected;
        Boolean bool12 = this.isOEMUnlockAllowed;
        Boolean bool13 = this.isSimPresent;
        String str9 = this.merchantId;
        Boolean bool14 = this.mitmAttackDetected;
        Boolean bool15 = this.mockgps;
        String str10 = this.model;
        NetworkInformation networkInformation = this.networkInformation;
        String str11 = this.package;
        Boolean bool16 = this.remoteDesktop;
        String str12 = this.requestId;
        Long l4 = this.requestTimestamp;
        List<String> list = this.riskCauses;
        String str13 = this.riskLevel;
        Double d4 = this.riskScore;
        Boolean bool17 = this.rooted;
        Boolean bool18 = this.screenSharing;
        String str14 = this.sessionId;
        Integer num3 = this.statusCode;
        Long l5 = this.timestamp;
        Integer num4 = this.totalUniqueUserId;
        String str15 = this.userId;
        Boolean bool19 = this.voiceCallDetected;
        StringBuilder sb = new StringBuilder("Insights(GPSLocation=");
        sb.append(gPSLocation);
        sb.append(", IP=");
        sb.append(str);
        sb.append(", IPLocation=");
        sb.append(iPLocation);
        sb.append(", IPSecurity=");
        sb.append(iPSecurity);
        sb.append(", IPType=");
        a.z(sb, str2, ", OS=", str3, ", accessibilityEnabled=");
        a1.z(sb, bool, ", adbConnected=", bool2, ", adbEnabled=");
        sb.append(bool3);
        sb.append(", appCategoryBreakup=");
        sb.append(appCategoryBreakup);
        sb.append(", appInstallerSource=");
        androidx.activity.a.y(num, str4, ", appProfileRisk=", ", behaviouralRiskLevel=", sb);
        sb.append(str5);
        sb.append(", categoryScores=");
        sb.append(appCategoryBreakup2);
        sb.append(", confidenceScore=");
        sb.append(d2);
        sb.append(", createdAt=");
        sb.append(l2);
        sb.append(", debuggable=");
        a1.z(sb, bool4, ", developerMode=", bool5, ", deviceRiskLevel=");
        sb.append(str6);
        sb.append(", deviceRiskScore=");
        sb.append(d3);
        sb.append(", emulator=");
        k.A(sb, bool6, ", factoryResetRisk=", str7, ", clientMetaInfo=");
        sb.append(map);
        sb.append(", factoryResetTime=");
        sb.append(l3);
        sb.append(", fingerprint=");
        androidx.activity.a.y(num2, str8, ", firstSeenDays=", ", googlePlayStoreInstall=", sb);
        a1.z(sb, bool7, ", isAppCloned=", bool8, ", isAppTampered=");
        a1.z(sb, bool9, ", isDebuggingEnabled=", bool10, ", isHookingDetected=");
        a1.z(sb, bool11, ", isOEMUnlockAllowed=", bool12, ", isSimPresent=");
        k.A(sb, bool13, ", merchantId=", str9, ", mitmAttackDetected=");
        a1.z(sb, bool14, ", mockgps=", bool15, ", model=");
        sb.append(str10);
        sb.append(", networkInformation=");
        sb.append(networkInformation);
        sb.append(", package=");
        k.B(sb, str11, ", remoteDesktop=", bool16, ", requestId=");
        sb.append(str12);
        sb.append(", requestTimestamp=");
        sb.append(l4);
        sb.append(", riskCauses=");
        androidx.activity.a.B(sb, list, ", riskLevel=", str13, ", riskScore=");
        sb.append(d4);
        sb.append(", rooted=");
        sb.append(bool17);
        sb.append(", screenSharing=");
        k.A(sb, bool18, ", sessionId=", str14, ", statusCode=");
        sb.append(num3);
        sb.append(", timestamp=");
        sb.append(l5);
        sb.append(", totalUniqueUserId=");
        a1.y(num4, ", userId=", str15, ", voiceCallDetected=", sb);
        return k.j(sb, bool19, ")");
    }
}
