package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class e6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Cta ctaDecode = null;
        ThemeDropWidget.PopupInfo popupInfoDecode = null;
        Boolean boolDecode = null;
        Boolean boolDecode2 = null;
        RefreshConfig refreshConfigDecode = null;
        RefreshConfig refreshConfigDecode2 = null;
        RefreshConfig refreshConfigDecode3 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new EndAction(ctaDecode, popupInfoDecode, boolDecode, boolDecode2, refreshConfigDecode, refreshConfigDecode2, refreshConfigDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    popupInfoDecode = ThemeDropWidget.PopupInfo.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    boolDecode = ProtoAdapter.BOOL.decode(protoReader);
                    break;
                case 4:
                    boolDecode2 = ProtoAdapter.BOOL.decode(protoReader);
                    break;
                case 5:
                    refreshConfigDecode = RefreshConfig.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    refreshConfigDecode2 = RefreshConfig.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    refreshConfigDecode3 = RefreshConfig.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        EndAction endAction = (EndAction) obj;
        Cta.ADAPTER.encodeWithTag(protoWriter, 1, endAction.getCta());
        ThemeDropWidget.PopupInfo.ADAPTER.encodeWithTag(protoWriter, 2, endAction.getPopup_info());
        ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
        protoAdapter.encodeWithTag(protoWriter, 3, endAction.getRemove_widget());
        protoAdapter.encodeWithTag(protoWriter, 4, endAction.getScreen_refresh());
        ProtoAdapter<RefreshConfig> protoAdapter2 = RefreshConfig.ADAPTER;
        protoAdapter2.encodeWithTag(protoWriter, 5, endAction.getScreen_refresh_config());
        protoAdapter2.encodeWithTag(protoWriter, 6, endAction.getWidget_refresh_config());
        protoAdapter2.encodeWithTag(protoWriter, 7, endAction.getCard_refresh_config());
        protoWriter.writeBytes(endAction.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        EndAction endAction = (EndAction) obj;
        int iEncodedSizeWithTag = ThemeDropWidget.PopupInfo.ADAPTER.encodedSizeWithTag(2, endAction.getPopup_info()) + Cta.ADAPTER.encodedSizeWithTag(1, endAction.getCta()) + endAction.unknownFields().e();
        ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
        int iEncodedSizeWithTag2 = protoAdapter.encodedSizeWithTag(4, endAction.getScreen_refresh()) + protoAdapter.encodedSizeWithTag(3, endAction.getRemove_widget()) + iEncodedSizeWithTag;
        ProtoAdapter<RefreshConfig> protoAdapter2 = RefreshConfig.ADAPTER;
        return protoAdapter2.encodedSizeWithTag(7, endAction.getCard_refresh_config()) + protoAdapter2.encodedSizeWithTag(6, endAction.getWidget_refresh_config()) + protoAdapter2.encodedSizeWithTag(5, endAction.getScreen_refresh_config()) + iEncodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        EndAction endAction = (EndAction) obj;
        Cta cta = endAction.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        ThemeDropWidget.PopupInfo popup_info = endAction.getPopup_info();
        ThemeDropWidget.PopupInfo popupInfoRedact = popup_info != null ? ThemeDropWidget.PopupInfo.ADAPTER.redact(popup_info) : null;
        RefreshConfig screen_refresh_config = endAction.getScreen_refresh_config();
        RefreshConfig refreshConfigRedact = screen_refresh_config != null ? RefreshConfig.ADAPTER.redact(screen_refresh_config) : null;
        RefreshConfig widget_refresh_config = endAction.getWidget_refresh_config();
        RefreshConfig refreshConfigRedact2 = widget_refresh_config != null ? RefreshConfig.ADAPTER.redact(widget_refresh_config) : null;
        RefreshConfig card_refresh_config = endAction.getCard_refresh_config();
        return EndAction.a(endAction, ctaRedact, popupInfoRedact, refreshConfigRedact, refreshConfigRedact2, card_refresh_config != null ? RefreshConfig.ADAPTER.redact(card_refresh_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        EndAction endAction = (EndAction) obj;
        reverseProtoWriter.writeBytes(endAction.unknownFields());
        ProtoAdapter<RefreshConfig> protoAdapter = RefreshConfig.ADAPTER;
        protoAdapter.encodeWithTag(reverseProtoWriter, 7, endAction.getCard_refresh_config());
        protoAdapter.encodeWithTag(reverseProtoWriter, 6, endAction.getWidget_refresh_config());
        protoAdapter.encodeWithTag(reverseProtoWriter, 5, endAction.getScreen_refresh_config());
        ProtoAdapter<Boolean> protoAdapter2 = ProtoAdapter.BOOL;
        protoAdapter2.encodeWithTag(reverseProtoWriter, 4, endAction.getScreen_refresh());
        protoAdapter2.encodeWithTag(reverseProtoWriter, 3, endAction.getRemove_widget());
        ThemeDropWidget.PopupInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, endAction.getPopup_info());
        Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 1, endAction.getCta());
    }
}
