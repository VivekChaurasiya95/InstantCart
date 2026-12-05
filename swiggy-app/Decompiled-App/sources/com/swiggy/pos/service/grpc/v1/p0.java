package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class p0 extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x002b. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        OrderDetails orderDetailsDecode;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        OrderDetails orderDetails = null;
        CustomerDetails customerDetailsDecode = null;
        OutletDetails outletDetailsDecode = null;
        DeliveryDetails deliveryDetailsDecode = null;
        OrderStatus orderStatusDecode = null;
        ETA etaDecode = null;
        Configurations configurationsDecode = null;
        RatingInfo ratingInfoDecode = null;
        TippingInfo tippingInfoDecode = null;
        DeliveryInstructions deliveryInstructionsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            CustomerDetails customerDetails = customerDetailsDecode;
            if (iNextTag == -1) {
                return new TrackOrderV3(orderDetails, customerDetails, outletDetailsDecode, deliveryDetailsDecode, orderStatusDecode, etaDecode, arrayList, configurationsDecode, arrayList2, arrayList3, ratingInfoDecode, tippingInfoDecode, deliveryInstructionsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    orderDetailsDecode = OrderDetails.ADAPTER.decode(protoReader);
                    customerDetailsDecode = customerDetails;
                    break;
                case 2:
                    customerDetailsDecode = CustomerDetails.ADAPTER.decode(protoReader);
                    orderDetailsDecode = orderDetails;
                    break;
                case 3:
                    outletDetailsDecode = OutletDetails.ADAPTER.decode(protoReader);
                    customerDetailsDecode = customerDetails;
                    orderDetailsDecode = orderDetails;
                    break;
                case 4:
                    deliveryDetailsDecode = DeliveryDetails.ADAPTER.decode(protoReader);
                    customerDetailsDecode = customerDetails;
                    orderDetailsDecode = orderDetails;
                    break;
                case 5:
                    orderStatusDecode = OrderStatus.ADAPTER.decode(protoReader);
                    customerDetailsDecode = customerDetails;
                    orderDetailsDecode = orderDetails;
                    break;
                case 6:
                    etaDecode = ETA.ADAPTER.decode(protoReader);
                    customerDetailsDecode = customerDetails;
                    orderDetailsDecode = orderDetails;
                    break;
                case 7:
                    arrayList.add(Messages.ADAPTER.decode(protoReader));
                    orderDetailsDecode = orderDetails;
                    customerDetailsDecode = customerDetails;
                    break;
                case 8:
                    configurationsDecode = Configurations.ADAPTER.decode(protoReader);
                    customerDetailsDecode = customerDetails;
                    orderDetailsDecode = orderDetails;
                    break;
                case 9:
                    arrayList2.add(NextBasedAction.ADAPTER.decode(protoReader));
                    orderDetailsDecode = orderDetails;
                    customerDetailsDecode = customerDetails;
                    break;
                case 10:
                    arrayList3.add(Counter.ADAPTER.decode(protoReader));
                    orderDetailsDecode = orderDetails;
                    customerDetailsDecode = customerDetails;
                    break;
                case 11:
                    ratingInfoDecode = RatingInfo.ADAPTER.decode(protoReader);
                    customerDetailsDecode = customerDetails;
                    orderDetailsDecode = orderDetails;
                    break;
                case 12:
                    tippingInfoDecode = TippingInfo.ADAPTER.decode(protoReader);
                    customerDetailsDecode = customerDetails;
                    orderDetailsDecode = orderDetails;
                    break;
                case 13:
                    deliveryInstructionsDecode = DeliveryInstructions.ADAPTER.decode(protoReader);
                    customerDetailsDecode = customerDetails;
                    orderDetailsDecode = orderDetails;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    orderDetailsDecode = orderDetails;
                    customerDetailsDecode = customerDetails;
                    break;
            }
            orderDetails = orderDetailsDecode;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TrackOrderV3 trackOrderV3 = (TrackOrderV3) obj;
        if (trackOrderV3.getOrder_details() != null) {
            OrderDetails.ADAPTER.encodeWithTag(protoWriter, 1, trackOrderV3.getOrder_details());
        }
        if (trackOrderV3.getCustomer() != null) {
            CustomerDetails.ADAPTER.encodeWithTag(protoWriter, 2, trackOrderV3.getCustomer());
        }
        if (trackOrderV3.getOutlet_details() != null) {
            OutletDetails.ADAPTER.encodeWithTag(protoWriter, 3, trackOrderV3.getOutlet_details());
        }
        if (trackOrderV3.getDelivery_details() != null) {
            DeliveryDetails.ADAPTER.encodeWithTag(protoWriter, 4, trackOrderV3.getDelivery_details());
        }
        if (trackOrderV3.getOrder_status() != null) {
            OrderStatus.ADAPTER.encodeWithTag(protoWriter, 5, trackOrderV3.getOrder_status());
        }
        if (trackOrderV3.getEta() != null) {
            ETA.ADAPTER.encodeWithTag(protoWriter, 6, trackOrderV3.getEta());
        }
        Messages.ADAPTER.asRepeated().encodeWithTag(protoWriter, 7, trackOrderV3.getMessages());
        if (trackOrderV3.getConfiguration() != null) {
            Configurations.ADAPTER.encodeWithTag(protoWriter, 8, trackOrderV3.getConfiguration());
        }
        NextBasedAction.ADAPTER.asRepeated().encodeWithTag(protoWriter, 9, trackOrderV3.getNext_based_actions());
        Counter.ADAPTER.asRepeated().encodeWithTag(protoWriter, 10, trackOrderV3.getCounters());
        if (trackOrderV3.getRating_info() != null) {
            RatingInfo.ADAPTER.encodeWithTag(protoWriter, 11, trackOrderV3.getRating_info());
        }
        if (trackOrderV3.getTipping_info() != null) {
            TippingInfo.ADAPTER.encodeWithTag(protoWriter, 12, trackOrderV3.getTipping_info());
        }
        if (trackOrderV3.getDelivery_instructions() != null) {
            DeliveryInstructions.ADAPTER.encodeWithTag(protoWriter, 13, trackOrderV3.getDelivery_instructions());
        }
        protoWriter.writeBytes(trackOrderV3.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TrackOrderV3 trackOrderV3 = (TrackOrderV3) obj;
        int iE = trackOrderV3.unknownFields().e();
        if (trackOrderV3.getOrder_details() != null) {
            iE += OrderDetails.ADAPTER.encodedSizeWithTag(1, trackOrderV3.getOrder_details());
        }
        if (trackOrderV3.getCustomer() != null) {
            iE += CustomerDetails.ADAPTER.encodedSizeWithTag(2, trackOrderV3.getCustomer());
        }
        if (trackOrderV3.getOutlet_details() != null) {
            iE += OutletDetails.ADAPTER.encodedSizeWithTag(3, trackOrderV3.getOutlet_details());
        }
        if (trackOrderV3.getDelivery_details() != null) {
            iE += DeliveryDetails.ADAPTER.encodedSizeWithTag(4, trackOrderV3.getDelivery_details());
        }
        if (trackOrderV3.getOrder_status() != null) {
            iE += OrderStatus.ADAPTER.encodedSizeWithTag(5, trackOrderV3.getOrder_status());
        }
        if (trackOrderV3.getEta() != null) {
            iE += ETA.ADAPTER.encodedSizeWithTag(6, trackOrderV3.getEta());
        }
        int iEncodedSizeWithTag = Messages.ADAPTER.asRepeated().encodedSizeWithTag(7, trackOrderV3.getMessages()) + iE;
        if (trackOrderV3.getConfiguration() != null) {
            iEncodedSizeWithTag += Configurations.ADAPTER.encodedSizeWithTag(8, trackOrderV3.getConfiguration());
        }
        int iEncodedSizeWithTag2 = Counter.ADAPTER.asRepeated().encodedSizeWithTag(10, trackOrderV3.getCounters()) + NextBasedAction.ADAPTER.asRepeated().encodedSizeWithTag(9, trackOrderV3.getNext_based_actions()) + iEncodedSizeWithTag;
        if (trackOrderV3.getRating_info() != null) {
            iEncodedSizeWithTag2 += RatingInfo.ADAPTER.encodedSizeWithTag(11, trackOrderV3.getRating_info());
        }
        if (trackOrderV3.getTipping_info() != null) {
            iEncodedSizeWithTag2 += TippingInfo.ADAPTER.encodedSizeWithTag(12, trackOrderV3.getTipping_info());
        }
        return trackOrderV3.getDelivery_instructions() != null ? DeliveryInstructions.ADAPTER.encodedSizeWithTag(13, trackOrderV3.getDelivery_instructions()) + iEncodedSizeWithTag2 : iEncodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TrackOrderV3 trackOrderV3 = (TrackOrderV3) obj;
        OrderDetails order_details = trackOrderV3.getOrder_details();
        OrderDetails orderDetailsRedact = order_details != null ? OrderDetails.ADAPTER.redact(order_details) : null;
        CustomerDetails customer = trackOrderV3.getCustomer();
        CustomerDetails customerDetailsRedact = customer != null ? CustomerDetails.ADAPTER.redact(customer) : null;
        OutletDetails outlet_details = trackOrderV3.getOutlet_details();
        OutletDetails outletDetailsRedact = outlet_details != null ? OutletDetails.ADAPTER.redact(outlet_details) : null;
        DeliveryDetails delivery_details = trackOrderV3.getDelivery_details();
        DeliveryDetails deliveryDetailsRedact = delivery_details != null ? DeliveryDetails.ADAPTER.redact(delivery_details) : null;
        OrderStatus order_status = trackOrderV3.getOrder_status();
        OrderStatus orderStatusRedact = order_status != null ? OrderStatus.ADAPTER.redact(order_status) : null;
        ETA eta = trackOrderV3.getEta();
        ETA etaRedact = eta != null ? ETA.ADAPTER.redact(eta) : null;
        List<Messages> listM256redactElements = Internal.m256redactElements(trackOrderV3.getMessages(), Messages.ADAPTER);
        Configurations configuration = trackOrderV3.getConfiguration();
        Configurations configurationsRedact = configuration != null ? Configurations.ADAPTER.redact(configuration) : null;
        List<NextBasedAction> listM256redactElements2 = Internal.m256redactElements(trackOrderV3.getNext_based_actions(), NextBasedAction.ADAPTER);
        List<Counter> listM256redactElements3 = Internal.m256redactElements(trackOrderV3.getCounters(), Counter.ADAPTER);
        RatingInfo rating_info = trackOrderV3.getRating_info();
        RatingInfo ratingInfoRedact = rating_info != null ? RatingInfo.ADAPTER.redact(rating_info) : null;
        TippingInfo tipping_info = trackOrderV3.getTipping_info();
        TippingInfo tippingInfoRedact = tipping_info != null ? TippingInfo.ADAPTER.redact(tipping_info) : null;
        DeliveryInstructions delivery_instructions = trackOrderV3.getDelivery_instructions();
        return trackOrderV3.copy(orderDetailsRedact, customerDetailsRedact, outletDetailsRedact, deliveryDetailsRedact, orderStatusRedact, etaRedact, listM256redactElements, configurationsRedact, listM256redactElements2, listM256redactElements3, ratingInfoRedact, tippingInfoRedact, delivery_instructions != null ? DeliveryInstructions.ADAPTER.redact(delivery_instructions) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TrackOrderV3 trackOrderV3 = (TrackOrderV3) obj;
        reverseProtoWriter.writeBytes(trackOrderV3.unknownFields());
        if (trackOrderV3.getDelivery_instructions() != null) {
            DeliveryInstructions.ADAPTER.encodeWithTag(reverseProtoWriter, 13, trackOrderV3.getDelivery_instructions());
        }
        if (trackOrderV3.getTipping_info() != null) {
            TippingInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 12, trackOrderV3.getTipping_info());
        }
        if (trackOrderV3.getRating_info() != null) {
            RatingInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 11, trackOrderV3.getRating_info());
        }
        Counter.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 10, trackOrderV3.getCounters());
        NextBasedAction.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 9, trackOrderV3.getNext_based_actions());
        if (trackOrderV3.getConfiguration() != null) {
            Configurations.ADAPTER.encodeWithTag(reverseProtoWriter, 8, trackOrderV3.getConfiguration());
        }
        Messages.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 7, trackOrderV3.getMessages());
        if (trackOrderV3.getEta() != null) {
            ETA.ADAPTER.encodeWithTag(reverseProtoWriter, 6, trackOrderV3.getEta());
        }
        if (trackOrderV3.getOrder_status() != null) {
            OrderStatus.ADAPTER.encodeWithTag(reverseProtoWriter, 5, trackOrderV3.getOrder_status());
        }
        if (trackOrderV3.getDelivery_details() != null) {
            DeliveryDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 4, trackOrderV3.getDelivery_details());
        }
        if (trackOrderV3.getOutlet_details() != null) {
            OutletDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 3, trackOrderV3.getOutlet_details());
        }
        if (trackOrderV3.getCustomer() != null) {
            CustomerDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 2, trackOrderV3.getCustomer());
        }
        if (trackOrderV3.getOrder_details() != null) {
            OrderDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 1, trackOrderV3.getOrder_details());
        }
    }
}
