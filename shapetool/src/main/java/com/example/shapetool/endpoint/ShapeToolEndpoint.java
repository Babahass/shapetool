package com.example.shapetool.endpoint;

import com.example.shapetool.exception.ShapeToolFaultException;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

/**
 * SOAP endpoint for all ShapeTool area operations.
 * Uses document/literal style with namespace http://example.com/shapetool.
 */
@Endpoint
public class ShapeToolEndpoint {

    private static final String NAMESPACE = "http://example.com/shapetool";

    // ─────────────────────────────────────────────
    //  circleArea  –  A = π * r²
    // ─────────────────────────────────────────────
    @PayloadRoot(namespace = NAMESPACE, localPart = "circleAreaRequest")
    @ResponsePayload
    public CircleAreaResponse circleArea(@RequestPayload CircleAreaRequest request) {
        validate("radius", request.getRadius());
        double area = Math.PI * request.getRadius() * request.getRadius();
        return new CircleAreaResponse(area);
    }

    // ─────────────────────────────────────────────
    //  squareArea  –  A = side²
    // ─────────────────────────────────────────────
    @PayloadRoot(namespace = NAMESPACE, localPart = "squareAreaRequest")
    @ResponsePayload
    public SquareAreaResponse squareArea(@RequestPayload SquareAreaRequest request) {
        validate("side", request.getSide());
        double area = request.getSide() * request.getSide();
        return new SquareAreaResponse(area);
    }

    // ─────────────────────────────────────────────
    //  rectangleArea  –  A = length * width
    // ─────────────────────────────────────────────
    @PayloadRoot(namespace = NAMESPACE, localPart = "rectangleAreaRequest")
    @ResponsePayload
    public RectangleAreaResponse rectangleArea(@RequestPayload RectangleAreaRequest request) {
        validate("length", request.getLength());
        validate("width",  request.getWidth());
        double area = request.getLength() * request.getWidth();
        return new RectangleAreaResponse(area);
    }

    // ─────────────────────────────────────────────
    //  parallelogramArea  –  A = base * height
    // ─────────────────────────────────────────────
    @PayloadRoot(namespace = NAMESPACE, localPart = "parallelogramAreaRequest")
    @ResponsePayload
    public ParallelogramAreaResponse parallelogramArea(
            @RequestPayload ParallelogramAreaRequest request) {
        validate("base",   request.getBase());
        validate("height", request.getHeight());
        double area = request.getBase() * request.getHeight();
        return new ParallelogramAreaResponse(area);
    }

    // ─────────────────────────────────────────────
    //  triangleArea  –  A = 0.5 * base * height
    // ─────────────────────────────────────────────
    @PayloadRoot(namespace = NAMESPACE, localPart = "triangleAreaRequest")
    @ResponsePayload
    public TriangleAreaResponse triangleArea(@RequestPayload TriangleAreaRequest request) {
        validate("base",   request.getBase());
        validate("height", request.getHeight());
        double area = 0.5 * request.getBase() * request.getHeight();
        return new TriangleAreaResponse(area);
    }

    // ─────────────────────────────────────────────
    //  Validation helper
    // ─────────────────────────────────────────────
    private void validate(String field, double value) {
        if (value <= 0) {
            throw new ShapeToolFaultException(
                "Invalid value for '" + field + "': must be greater than zero, got " + value
            );
        }
    }

    // ─────────────────────────────────────────────
    //  Inner request / response classes (JAXB)
    // ─────────────────────────────────────────────

    @XmlRootElement(name = "circleAreaRequest",  namespace = NAMESPACE)
    @XmlAccessorType(XmlAccessType.FIELD)
    public static class CircleAreaRequest {
        @XmlElement(required = true) private double radius;
        public double getRadius() { return radius; }
    }

    @XmlRootElement(name = "circleAreaResponse", namespace = NAMESPACE)
    @XmlAccessorType(XmlAccessType.FIELD)
    public static class CircleAreaResponse {
        private double area;
        public CircleAreaResponse() {}
        public CircleAreaResponse(double area) { this.area = area; }
    }

    @XmlRootElement(name = "squareAreaRequest",  namespace = NAMESPACE)
    @XmlAccessorType(XmlAccessType.FIELD)
    public static class SquareAreaRequest {
        @XmlElement(required = true) private double side;
        public double getSide() { return side; }
    }

    @XmlRootElement(name = "squareAreaResponse", namespace = NAMESPACE)
    @XmlAccessorType(XmlAccessType.FIELD)
    public static class SquareAreaResponse {
        private double area;
        public SquareAreaResponse() {}
        public SquareAreaResponse(double area) { this.area = area; }
    }

    @XmlRootElement(name = "rectangleAreaRequest",  namespace = NAMESPACE)
    @XmlAccessorType(XmlAccessType.FIELD)
    public static class RectangleAreaRequest {
        @XmlElement(required = true) private double length;
        @XmlElement(required = true) private double width;
        public double getLength() { return length; }
        public double getWidth()  { return width;  }
    }

    @XmlRootElement(name = "rectangleAreaResponse", namespace = NAMESPACE)
    @XmlAccessorType(XmlAccessType.FIELD)
    public static class RectangleAreaResponse {
        private double area;
        public RectangleAreaResponse() {}
        public RectangleAreaResponse(double area) { this.area = area; }
    }

    @XmlRootElement(name = "parallelogramAreaRequest",  namespace = NAMESPACE)
    @XmlAccessorType(XmlAccessType.FIELD)
    public static class ParallelogramAreaRequest {
        @XmlElement(required = true) private double base;
        @XmlElement(required = true) private double height;
        public double getBase()   { return base;   }
        public double getHeight() { return height; }
    }

    @XmlRootElement(name = "parallelogramAreaResponse", namespace = NAMESPACE)
    @XmlAccessorType(XmlAccessType.FIELD)
    public static class ParallelogramAreaResponse {
        private double area;
        public ParallelogramAreaResponse() {}
        public ParallelogramAreaResponse(double area) { this.area = area; }
    }

    @XmlRootElement(name = "triangleAreaRequest",  namespace = NAMESPACE)
    @XmlAccessorType(XmlAccessType.FIELD)
    public static class TriangleAreaRequest {
        @XmlElement(required = true) private double base;
        @XmlElement(required = true) private double height;
        public double getBase()   { return base;   }
        public double getHeight() { return height; }
    }

    @XmlRootElement(name = "triangleAreaResponse", namespace = NAMESPACE)
    @XmlAccessorType(XmlAccessType.FIELD)
    public static class TriangleAreaResponse {
        private double area;
        public TriangleAreaResponse() {}
        public TriangleAreaResponse(double area) { this.area = area; }
    }
}
