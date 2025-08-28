import { Routes } from '@angular/router';
import { Home } from './home/home';
import { Courses } from './courses/courses';
import { AdminLogin } from './admin-login/admin-login';
import { StudentLogin } from './student-login/student-login';
import { Booking } from './booking/booking';
import { AddCourses } from './add-courses/add-courses';
import { ViewBookings } from './view-bookings/view-bookings';

export const routes: Routes = [
    {path: '', component: Home},
    {path: 'courses', component: Courses},
    {path: 'admin-login', component: AdminLogin},
    {path: 'student-login', component: StudentLogin},
    {path: 'booking', component: Booking},
    {path: 'add-course', component: AddCourses},
    {path: 'view-booking', component: ViewBookings},
];
