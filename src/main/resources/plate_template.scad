plate_width = 100;
plate_thickness = 5;
plate_corner_radius = 3;
plate_padding = 20;
height_scale = 1;
magnet_hole_diameter = 5.4;
magnet_hole_depth = 2.5;
magnet_hole_inset = 10;
plate_color = "black";

$fn = 50;

image_pixel_plate(image_width, pixel_data);

module image_pixel_plate(image_width, data) {
    base_plate();
    pixels(image_width, data);
}

module pixels(image_width, data) {
    pixel_width = (plate_width - plate_padding * 2) / image_width;

    translate([plate_padding, plate_padding, plate_thickness])
        scale([pixel_width, pixel_width, height_scale]) {
            for (pixel = data) {
                translate([pixel.x, pixel.y])
                    color(pixel[3])
                        cube([1, 1, pixel.z]);
            }
        }
}


module base_plate() {
    difference() {
        color(plate_color)
            linear_extrude(plate_thickness)
                rounded_rectangle(plate_width, plate_width, plate_corner_radius);
        magnet_holes();
    }
}

module magnet_holes() {
    hole_points = [
            [(plate_width / 2), magnet_hole_inset], // top
            [(plate_width / 2), plate_width - magnet_hole_inset], // bottom
            [magnet_hole_inset, (plate_width / 2)], // left
            [plate_width - magnet_hole_inset, (plate_width / 2)], // right
        ];

    linear_extrude(magnet_hole_depth)
        for (p = hole_points) {
            translate([p.x, p.y])
                circle(d = magnet_hole_diameter);
        }
}

module rounded_rectangle(width, depth, corner_radius) {
    corners_points = [
            [corner_radius, corner_radius],
            [width - corner_radius, corner_radius],
            [width - corner_radius, depth - corner_radius],
            [corner_radius, depth - corner_radius],
        ];

    hull() {
        for (p = corners_points) {
            translate([p.x, p.y, -1])
                circle(corner_radius);
        }
    }
}

//%%DATA_SECTION%%