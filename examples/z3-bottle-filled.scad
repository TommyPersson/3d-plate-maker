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

// DATA SECTION
image_width = 16;
image_height = 16;
pixel_data = [
  [2, 8, 2.0, "#f8f8f8"],
  [2, 7, 2.0, "#f8f8f8"],
  [2, 6, 2.0, "#f8f8f8"],
  [2, 5, 2.0, "#f8f8f8"],
  [2, 4, 2.0, "#f8f8f8"],
  [2, 3, 2.0, "#f8f8f8"],
  [3, 9, 2.0, "#f8f8f8"],
  [3, 8, 3.0, "#c00000"],
  [3, 7, 3.0, "#c00000"],
  [3, 6, 3.0, "#c00000"],
  [3, 5, 3.0, "#c00000"],
  [3, 4, 3.0, "#c00000"],
  [3, 3, 3.0, "#c00000"],
  [3, 2, 2.0, "#f8f8f8"],
  [4, 13, 2.0, "#f8f8f8"],
  [4, 12, 2.0, "#f8f8f8"],
  [4, 10, 2.0, "#f8f8f8"],
  [4, 8, 2.0, "#f8f8f8"],
  [4, 7, 3.0, "#c00000"],
  [4, 6, 3.0, "#c00000"],
  [4, 5, 3.0, "#c00000"],
  [4, 4, 3.0, "#c00000"],
  [4, 3, 3.0, "#c00000"],
  [4, 2, 2.0, "#f8f8f8"],
  [5, 14, 2.0, "#f8f8f8"],
  [5, 13, 2.0, "#f8f8f8"],
  [5, 12, 2.0, "#f8f8f8"],
  [5, 11, 2.0, "#f8f8f8"],
  [5, 7, 2.0, "#f8f8f8"],
  [5, 6, 3.0, "#c00000"],
  [5, 5, 3.0, "#c00000"],
  [5, 4, 3.0, "#c00000"],
  [5, 3, 3.0, "#c00000"],
  [5, 2, 3.0, "#c00000"],
  [5, 1, 2.0, "#f8f8f8"],
  [6, 14, 2.0, "#f8f8f8"],
  [6, 12, 2.0, "#f8f8f8"],
  [6, 11, 2.0, "#f8f8f8"],
  [6, 7, 2.0, "#f8f8f8"],
  [6, 6, 3.0, "#c00000"],
  [6, 5, 3.0, "#c00000"],
  [6, 4, 3.0, "#c00000"],
  [6, 3, 3.0, "#c00000"],
  [6, 2, 3.0, "#c00000"],
  [6, 1, 2.0, "#f8f8f8"],
  [7, 14, 2.0, "#f8f8f8"],
  [7, 12, 2.0, "#f8f8f8"],
  [7, 11, 2.0, "#f8f8f8"],
  [7, 7, 2.0, "#f8f8f8"],
  [7, 6, 3.0, "#c00000"],
  [7, 5, 3.0, "#c00000"],
  [7, 4, 3.0, "#c00000"],
  [7, 3, 2.0, "#f8f8f8"],
  [7, 2, 3.0, "#c00000"],
  [7, 1, 2.0, "#f8f8f8"],
  [8, 14, 2.0, "#f8f8f8"],
  [8, 12, 2.0, "#f8f8f8"],
  [8, 11, 2.0, "#f8f8f8"],
  [8, 7, 2.0, "#f8f8f8"],
  [8, 6, 3.0, "#c00000"],
  [8, 5, 3.0, "#c00000"],
  [8, 4, 3.0, "#c00000"],
  [8, 3, 3.0, "#c00000"],
  [8, 2, 3.0, "#c00000"],
  [8, 1, 2.0, "#f8f8f8"],
  [9, 14, 2.0, "#f8f8f8"],
  [9, 12, 2.0, "#f8f8f8"],
  [9, 11, 2.0, "#f8f8f8"],
  [9, 7, 2.0, "#f8f8f8"],
  [9, 6, 2.0, "#f8f8f8"],
  [9, 5, 3.0, "#c00000"],
  [9, 4, 3.0, "#c00000"],
  [9, 3, 3.0, "#c00000"],
  [9, 2, 3.0, "#c00000"],
  [9, 1, 2.0, "#f8f8f8"],
  [10, 14, 2.0, "#f8f8f8"],
  [10, 13, 2.0, "#f8f8f8"],
  [10, 12, 2.0, "#f8f8f8"],
  [10, 11, 2.0, "#f8f8f8"],
  [10, 7, 2.0, "#f8f8f8"],
  [10, 6, 3.0, "#c00000"],
  [10, 5, 3.0, "#c00000"],
  [10, 4, 3.0, "#c00000"],
  [10, 3, 2.0, "#f8f8f8"],
  [10, 2, 3.0, "#c00000"],
  [10, 1, 2.0, "#f8f8f8"],
  [11, 13, 2.0, "#f8f8f8"],
  [11, 12, 2.0, "#f8f8f8"],
  [11, 10, 2.0, "#f8f8f8"],
  [11, 8, 2.0, "#f8f8f8"],
  [11, 7, 3.0, "#c00000"],
  [11, 6, 2.0, "#f8f8f8"],
  [11, 5, 2.0, "#f8f8f8"],
  [11, 4, 2.0, "#f8f8f8"],
  [11, 3, 3.0, "#c00000"],
  [11, 2, 2.0, "#f8f8f8"],
  [12, 9, 2.0, "#f8f8f8"],
  [12, 8, 3.0, "#c00000"],
  [12, 7, 3.0, "#c00000"],
  [12, 6, 2.0, "#f8f8f8"],
  [12, 5, 2.0, "#f8f8f8"],
  [12, 4, 3.0, "#c00000"],
  [12, 3, 3.0, "#c00000"],
  [12, 2, 2.0, "#f8f8f8"],
  [13, 8, 2.0, "#f8f8f8"],
  [13, 7, 2.0, "#f8f8f8"],
  [13, 6, 2.0, "#f8f8f8"],
  [13, 5, 2.0, "#f8f8f8"],
  [13, 4, 2.0, "#f8f8f8"],
  [13, 3, 2.0, "#f8f8f8"]
];
